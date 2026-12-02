# GadgetsMenu — build environment

Gradle project that compiles the full **GadgetsMenu 4.24.0** plugin against Minecraft
**1.8.8 through 26.3** without running BuildTools locally. NMS classes come from the
[CodeMC NMS repository](https://docs.codemc.io/faq/using-nms-repository/); a test server is
provided by the [run-paper](https://github.com/jpenilla/run-task) plugin.

## Status

| Check | Result |
|---|---|
| `./gradlew build` | passes, produces `build/libs/GadgetsMenu-4.24.0.jar` (~2.2 MB) |
| NMS versions compiled | all 19 (`v1_8_R3` … `v26_3_R1`) |
| `./gradlew runServer` | boots Paper 1.8.8 and loads the plugin |
| `./gradlew compareJar` | PASS against the upstream release |
| Commands | `/gmenu about`, `/gmenu help`, `/gmysteryboxes help`, `/mysterydust help` all execute |
| Data files | 55 config files + SQLite database generated on first run |

### Parity with the upstream jar

Verified against `baseline/GadgetsMenu-4.24.0.jar` with `tools/compare-jars.ps1`
and `tools/run-scenario.ps1` (details in [tools/README.md](tools/README.md)):

| Level | Result |
|---|---|
| Entry inventory | 808 / 808 files, 0 missing, 0 extra |
| `plugin.yml` | byte-identical |
| Public API (`javap -protected`) | 769 / 769 classes identical |
| Bytecode (`javap -p -c`, synthetic names collapsed) | 769 / 769 classes identical |
| Console session on Paper 1.8.8 | 288 / 288 lines identical |

A byte-identical *jar* is not achievable: upstream was built with Maven and
`Build-Jdk: 25.0.1`, this project with Gradle and the JDK 21/25 toolchains.
Constant-pool ordering, debug tables and lambda numbering differ; none of it is
observable to the running plugin, which is what the levels above establish.

## Requirements

| Component | Version | Why |
|---|---|---|
| JDK | 21 | toolchain for shared code and 1.17–1.21 NMS |
| JDK | 25 | only for `v26_*` — those servers ship Java 25 class files |
| Gradle | 9.9.2 | wrapper included |
| Minecraft | 1.8.8 (default) | `runServer` target |

Gradle resolves the JDK 25 toolchain automatically from the local installation; no
`JAVA_HOME` juggling is needed.

## Quick start

```bash
mkdir -p run && printf 'eula=true\n' > run/eula.txt
./gradlew build        # full plugin jar
./gradlew runServer    # Paper 1.8.8 with the plugin installed
```

`run/` is git-ignored.

## How the build is structured

The plugin ships one NMS implementation per server version and selects at runtime.
Each implementation targets a different internal API, so they cannot share a classpath.
The build mirrors that:

```
com/                     shared code + 19 NMS implementation packages
depend/                  vendored NoteBlockAPI
stubs/src/main/java/     compile-time stand-ins for optional plugin APIs
```

**`main` source set** — everything under `com/` and `depend/` except `nms/v*`. Compiled
at `--release 8` against `paper-api 1.21.8` plus Adventure, Gson, Netty, JOML, Vault and
PlaceholderAPI. Java 8 bytecode because a 1.8.8 server runs Java 8.

**`stubs` source set** — the eight optional integrations (Vault, PlayerPoints,
LibsDisguises, iDisguise, DecentHolograms, TokenManager, CoinsAPI, ExcellentEconomy,
CloudNet) are soft dependencies guarded by a plugin-present check. Only the members the
plugin actually calls are declared. `compileOnly` everywhere: never packaged, never
wins over a real plugin at runtime.

**`nms<version>` source set** — one per target, each with its own
`org.spigotmc:spigot:<mc>-R0.1-SNAPSHOT` on the classpath:

| Bytecode | Versions | Reason |
|---|---|---|
| `--release 8` | 1.8.8 – 1.16.5 | those servers run Java 8 |
| `--release 17` | 1.17.1 – 1.21.11 | `instanceof` pattern matching in the sources |
| `--release 25` | 26.1 – 26.3 | the Spigot jars are Java 25 class files |

Every `nms*` output is merged into the single plugin jar.

## Configuration

`gradle.properties`:

| Property | Default | Meaning |
|---|---|---|
| `projectVersion` | `4.24.0` | jar name and `plugin.yml` version |
| `minecraftVersion` | `1.8.8` | version `runServer` boots |
| `javaVersion` | `21` | Gradle toolchain |
| `spigotVersion` | `1.8.8-R0.1-SNAPSHOT` | CodeMC coordinate |

Override from the command line. **On PowerShell, quote the whole argument**, otherwise
`-PprojectVersion=2.5.0` is split and Gradle looks for a task named `.0.0`:

```powershell
./gradlew.bat build "-PprojectVersion=2.5.0"
./gradlew build -PprojectVersion=2.5.0        # bash
```

## Upstream source fixes

Four defects in the decompiled upstream sources had to be corrected to compile:

| File | Defect |
|---|---|
| `CommandPermission.java` | `int var17 = true;` — decompiler leftover |
| `EntityListener.java` | raw `new ArrayList(blockList())` assigned to `Block` |
| `MySQLManager.java` | `catch (Exception e)` then calls `ex.printStackTrace()` |
| `MysteryVault.java` | ternary assigning a `Double` inside its own initializer |

And one class of naming collision in the 1.19+ sources: `this.aJ` / `this.bc` resolves to
the *method* of the same name rather than the field, because the field and a method share
a name in the obfuscated classes. Access through a typed reference fixes it:

```java
if (((net.minecraft.world.entity.Entity) this).aJ) { ... }
```

Also in 1.19+: `null` passed to `EntityLiving.a(WorldServer, ItemStack)` is ambiguous with
`EntityCreature.a(GeneratorAccess, EnumMobSpawn)` and needs an explicit
`(ItemStack) null` cast.

## Verification

`./gradlew build` is the gate; CI additionally asserts that the NMS classes are in the
jar and that `plugin.yml` got its version substituted:

```
unzip -l build/libs/*.jar | grep 'nms/v1_8_R3/NMSManagerImpl.class'
unzip -p build/libs/*.jar plugin.yml | grep -E '^version: [0-9]'
```

Runtime proof from this project:

```
[GadgetsMenu] Initializing module v1_8_R3
[GadgetsMenu] Successfully connected to SQLite database!
[Server] CMDTEST_OK
```

## License

Upstream GadgetsMenu is by YapZhenYie and is not open source. This repository is a
private build environment.
