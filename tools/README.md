# Verifying the rebuild against the upstream jar

Parity with the released plugin has to be reproducible, not asserted. `tools/compare-jars.ps1`
does the static side; `tools/run-scenario.ps1` does the runtime side.

## Static comparison

```powershell
# Fast gate — levels 1 and 2, about 10 seconds
pwsh -File tools/compare-jars.ps1 `
  -Original baseline/GadgetsMenu-4.24.0.jar `
  -Rebuilt  build/libs/GadgetsMenu-4.24.0.jar

# Full check — adds level 3, about 35 seconds
pwsh -File tools/compare-jars.ps1 `
  -Original baseline/GadgetsMenu-4.24.0.jar `
  -Rebuilt  build/libs/GadgetsMenu-4.24.0.jar -Deep
```

Via Gradle:

```powershell
./gradlew compareJar
```

| Level | What it checks | Measured |
|---|---|---|
| 1. Entry inventory | every file in both jars, hashed | 808 / 808, 0 missing, 0 extra |
| 2. Public API | `javap -protected` per class | 769 / 769 identical |
| 3. Internals | `javap -p -c`, synthetic names collapsed | 769 / 769 identical |

Result on this project: **PASS at all three levels.**

### Why level 3 needs normalisation

javac numbers compiler-generated members by traversal order, so two compilers can
emit different names for the same code:

- `lambda$method$N` — lambda bodies, numbered in discovery order
- `access$NNN` — synthetic accessors for private fields
- `this$N`, `val$name` — captured state in anonymous classes
- the parameter descriptor of an `InvokeDynamic` call site — the *slot order*
  passed to a private synthetic method

None of these are visible outside the defining class. The JVM links a lambda only
through the bootstrap site in that same class file, so the numbering cannot change
behaviour. Level 3 replaces them with a placeholder before comparing, and once it
does, every class matches exactly.

### The two resources that differ

| File | Status |
|---|---|
| `plugin.yml` | byte-identical |
| `META-INF/MANIFEST.MF` | differs by design |

Upstream records `Created-By: Apache Maven 3.9.11`, `Built-By: Yap Zhen Yie`,
`Build-Jdk: 25.0.1`. This build records the Gradle equivalents. That is build
provenance, not plugin content.

## Behavioural comparison

```powershell
pwsh -File tools/run-scenario.ps1 -Jar baseline/GadgetsMenu-4.24.0.jar -Out $env:TEMP\orig.txt
pwsh -File tools/run-scenario.ps1 -Jar build/libs/GadgetsMenu-4.24.0.jar -Out $env:TEMP\mine.txt
Compare-Object (Get-Content $env:TEMP\orig.txt) (Get-Content $env:TEMP\mine.txt)
```

Boots Paper 1.8.8 with the given jar, feeds a fixed console script, and captures
everything the server printed. Timestamps, seeds, ports and durations are
normalised out first. The script exercises:

```
gmenu about
gmenu help
gmenu help 2
gmysteryboxes help
gmysteryboxes check
mysterydust help
mysterydust check
gmenu reload confirm
```

**Result: 288 identical lines, 0 differences.** That covers command dispatch,
permission checks, help pagination, config generation and the reload path.

## Why not byte-identical jars

A byte-identical rebuild is not achievable across build toolchains. Upstream was
built with Maven and `Build-Jdk: 25.0.1`; this project builds with Gradle and the
JDK 21/25 toolchains. Different javac versions emit different constant-pool
ordering, different `LineNumberTable` and `SourceFile` entries, and different
synthetic-member numbering. All of that is invisible to the running plugin — which
is exactly what the three levels above demonstrate.

| Claim | Evidence |
|---|---|
| Same file set | 808 / 808 entries |
| `plugin.yml` identical | byte-for-byte |
| Public API identical | 769 / 769 classes |
| Bytecode identical modulo synthetic naming | 769 / 769 classes |
| Runtime behaviour identical | 288 / 288 console lines |

## Source corrections

Six places needed fixing to compile at all. Only one touches behaviour.

| File | Fix | Behaviour |
|---|---|---|
| `CommandPermission` | removed `int var17 = true;` | none — dead statement |
| `EntityListener` | `new ArrayList<Block>(...)` instead of a raw `ArrayList` | none — type witness only |
| `MySQLManager` | `e.printStackTrace()`, the catch names `e` not `ex` | none — error path prints |
| `MysteryVault` | self-assigning ternary rewritten as if/else | none — same value |
| `PathfinderGoalPanic` (1.19+) | `(ItemStack) null` to disambiguate an overload | none — same target method |
| `ArmorStandFollower` (1.19+) | `((Entity) this).aJ` to reach a field shadowed by a method | none — same field |

`LibDisguise` is the exception. The decompiler had widened two local variables to
`FlagWatcher`, but the lambdas capture them and call `setIgnited`/`setPowered` and
`setColor`, which `CreeperWatcher` and `SheepWatcher` declare. Restoring the narrow
types matching upstream is what makes those calls resolve — the widened form does
not compile at all, so the fix restores upstream intent rather than changing it.

## Baseline

The upstream jar is not redistributable, so it is git-ignored. Put it at
`baseline/GadgetsMenu-4.24.0.jar` to run either script.
