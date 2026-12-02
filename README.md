# GadgetsMenu — NMS development environment

Gradle project that compiles against the Minecraft **1.8.8** NMS classes without running
BuildTools locally. NMS comes from the [CodeMC NMS repository](https://docs.codemc.io/faq/using-nms-repository/);
running a test server is handled by the [run-paper](https://github.com/jpenilla/run-task) plugin.

## Requirements

| Component | Version |
|---|---|
| JDK | 21 (toolchain) |
| Gradle | 9.9.2 (wrapper included) |
| Minecraft | 1.8.8 |
| Spigot artifact | `org.spigotmc:spigot:1.8.8-R0.1-SNAPSHOT` |

## Quick start

```bash
./gradlew build        # compile + package
./gradlew runServer    # download and start a Paper 1.8.8 test server
```

The `runServer` task needs `run/eula.txt` with `eula=true`. Create it once:

```bash
mkdir -p run && printf 'eula=true\n' > run/eula.txt
```

`run/` is git-ignored.

## How the NMS dependency works

`repositories` declares `https://repo.codemc.io/repository/nms/`, and the dependency is:

```kotlin
compileOnly("org.spigotmc:spigot:1.8.8-R0.1-SNAPSHOT")
```

That artifact is the *full* server jar, not just the API. It contains:

- `org.bukkit.*` — the Bukkit API
- `net.minecraft.server.v1_8_R3.*` — the NMS internals
- `org.bukkit.craftbukkit.v1_8_R3.*` — the CraftBukkit bridge

So `import net.minecraft.server.v1_8_R3.MinecraftServer;` resolves with no extra setup.
`compileOnly` keeps all of it out of the produced jar, which is correct: the server
already provides every one of those classes at runtime.

## Configuration

All tunables live in `gradle.properties`:

| Property | Default | Meaning |
|---|---|---|
| `minecraftVersion` | `1.8.8` | Version `runServer` boots |
| `spigotVersion` | `1.8.8-R0.1-SNAPSHOT` | CodeMC NMS coordinate |
| `javaVersion` | `21` | Gradle toolchain |
| `targetBytecode` | `21` | `--release` passed to javac |
| `projectVersion` | `1.0.0` | Stamped into `plugin.yml` and the jar name |

Override any of them from the command line. **On PowerShell, quote the whole argument**,
otherwise `-PprojectVersion=2.5.0` gets split and Gradle looks for a task named `.0.0`:

```powershell
./gradlew.bat build "-PprojectVersion=2.5.0"    # PowerShell
./gradlew build -PprojectVersion=2.5.0          # bash
```

### Java 21 vs the 1.8.8 runtime

The toolchain is JDK 21 and Paper 1.8.8 starts fine on it — verified, `runServer` passes
`-DPaper.IgnoreJavaVersion=true` and the server reaches `Done (…)`.

A **real** 1.8.8 server normally runs on Java 8 and will refuse Java 21 bytecode. If you
plan to drop the jar onto one, build for Java 8 bytecode:

```properties
targetBytecode=8
```

Building with `--release 8` is fully supported by the JDK 21 toolchain.

## Layout

```
src/main/java/com/example/nms188/   verification plugin (NMSExample)
src/main/resources/plugin.yml       descriptor, ${version} filled at build time
com/                                upstream multi-version source tree (see below)
depend/                             vendored NoteBlockAPI
```

### About the `com/` tree

`com/` holds the upstream GadgetsMenu source for Minecraft 1.8.8 through 26.x. It is **not**
wired into this build. Of its 591 Java files, 258 reference post-1.8.8 API
(`org.bukkit.block.data`, `Registry`, `entity.Llama`, `org.joml`, …) and produce 6903
errors against the 1.8.8 classpath. Selecting the right subset per server version is a
separate task; this project deliberately compiles only `src/main/java` so the two never
collide.

## Verification checks

`./gradlew build runServer` is the end-to-end gate. The build also asserts, in CI, that the
compiled class really links to NMS:

```
javap -c -p -classpath build/classes/java/main \
  com.example.nms188.NMSExamplePlugin | grep 'net/minecraft/server/v1_8_R3'
```

## License

Upstream GadgetsMenu is by YapZhenYie. See the repository for upstream terms.
