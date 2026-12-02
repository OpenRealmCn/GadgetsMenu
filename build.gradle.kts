plugins {
    java
    id("xyz.jpenilla.run-paper") version "3.1.0"
}

group = "com.yapzhenyie"
version = providers.gradleProperty("projectVersion").getOrElse("4.24.0")

repositories {
    // CodeMC NMS — supplies the Spigot server jars whose NMS packages the plugin
    // implements against, without running BuildTools locally.
    maven("https://repo.codemc.io/repository/nms/") { name = "CodeMC-NMS" }
    maven("https://repo.codemc.io/repository/maven-public/") { name = "CodeMC" }
    // The Bukkit API the shared (non-versioned) code is written against.
    maven("https://repo.papermc.io/repository/maven-public/") { name = "PaperMC" }
    maven("https://repo.extendedclip.com/releases/") { name = "ExtendedClip" }
    maven("https://jitpack.io") { name = "JitPack" }
    mavenCentral()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(providers.gradleProperty("javaVersion").get().toInt())
    }
}

// ---------------------------------------------------------------------------
// NMS versions
// ---------------------------------------------------------------------------
// Each entry maps a versioned implementation package to the Spigot jar it targets.
// The plugin selects one at runtime; at build time each needs its own classpath,
// because the internal API differs between them.
data class McTarget(val nms: String, val mc: String, val release: Int)

val targets = listOf(
    McTarget("v1_8_R3",  "1.8.8",   8),
    McTarget("v1_12_R1", "1.12.2",  8),
    McTarget("v1_13_R2", "1.13.2",  8),
    McTarget("v1_14_R1", "1.14.4",  8),
    McTarget("v1_15_R1", "1.15.2",  8),
    McTarget("v1_16_R3", "1.16.5",  8),
    McTarget("v1_17_R1", "1.17.1", 17),
    McTarget("v1_18_R2", "1.18.2", 17),
    McTarget("v1_19_R1", "1.19.2", 17),
    McTarget("v1_19_R2", "1.19.3", 17),
    McTarget("v1_19_R3", "1.19.4", 17),
    McTarget("v1_20_R3", "1.20.4", 17),
    McTarget("v1_20_R4", "1.20.6", 17),
    McTarget("v1_21_R3", "1.21.4", 17),
    McTarget("v1_21_R6", "1.21.9", 17),
    McTarget("v1_21_R7", "1.21.11", 17),
    McTarget("v26_1_R1", "26.1", 25),
    McTarget("v26_2_R1", "26.2", 25),
    McTarget("v26_3_R1", "26.3", 25)
)

dependencies {
    // paper-api and spigot-api declare the same capability, so only one may be on
    // the classpath. paper-api wins: the shared code uses Registry, block.data and
    // PlayerProfile, which plain spigot-api does not expose.
    compileOnly("io.papermc.paper:paper-api:1.21.8-R0.1-SNAPSHOT")

    // Paper's API surface pulls Adventure transitively; declared explicitly so
    // CustomConfiguration and PlayerManager resolve ComponentEncoder / Translatable.
    compileOnly("net.kyori:adventure-api:4.17.0")
    compileOnly("net.kyori:adventure-key:4.17.0")
    compileOnly("net.kyori:adventure-text-serializer-gson:4.17.0")
    compileOnly("net.kyori:adventure-text-serializer-legacy:4.17.0")
    compileOnly("net.kyori:examination-api:1.3.0")

    compileOnly("org.jetbrains:annotations:24.1.0")
    compileOnly("commons-lang:commons-lang:2.6")
    compileOnly("com.google.code.gson:gson:2.10.1")
    compileOnly("io.netty:netty-buffer:4.1.115.Final")
    compileOnly("org.joml:joml:1.10.8")

    compileOnly("me.clip:placeholderapi:2.11.6") { isTransitive = false }
    // VaultAPI's pom pulls an ancient org.bukkit:bukkit that collides with
    // paper-api's capability; Vault is API-only, so take the jar alone.
    compileOnly("com.github.MilkBowl:VaultAPI:1.7") { isTransitive = false }

    // org.spigotmc.event.entity (EntityMountEvent / EntityDismountEvent) ships only
    // in the Spigot server jar, not in paper-api.
    compileOnly("org.spigotmc:spigot:1.16.5-R0.1-SNAPSHOT")
}

// ---------------------------------------------------------------------------
// Source sets
// ---------------------------------------------------------------------------
// main   shared code, which also contains the optional-dependency API stubs
// nms*   one per versioned implementation, each with its own Spigot jar
sourceSets {
    main {
        java.setSrcDirs(listOf("src/main/java"))
        // Versioned implementations belong to their own source sets.
        java.exclude("com/yapzhenyie/GadgetsMenu/nms/v*/**")
        java.exclude("com/yapzhenyie/GadgetsMenu/nms/v26_*/**")
    }
}

// Gradle 9 resolves by JVM compatibility variant and refuses a Java 21 API when
// compiling at --release 8. These artefacts are compileOnly and never loaded by
// this build's JVM, so ask for the Java 21 variant on the resolvable configurations.
listOf("compileClasspath", "testCompileClasspath").forEach { name ->
    configurations.named(name) {
        attributes {
            attribute(
                TargetJvmVersion.TARGET_JVM_VERSION_ATTRIBUTE,
                providers.gradleProperty("javaVersion").get().toInt()
            )
        }
    }
}

targets.forEach { target ->
    val set = sourceSets.create("nms${target.nms}") {
        java.setSrcDirs(listOf("src/main/java"))
        java.include("com/yapzhenyie/GadgetsMenu/nms/${target.nms}/**")
        compileClasspath += sourceSets.main.get().output
        compileClasspath += configurations.compileClasspath.get()
    }

    // The Spigot jars publish runtime dependencies whose metadata declares newer
    // JVM targets than the bytecode emitted here.
    configurations.named(set.compileClasspathConfigurationName) {
        attributes {
            attribute(
                TargetJvmVersion.TARGET_JVM_VERSION_ATTRIBUTE,
                providers.gradleProperty("javaVersion").get().toInt()
            )
        }
    }

    dependencies.add(
        set.implementationConfigurationName,
        "org.spigotmc:spigot:${target.mc}-R0.1-SNAPSHOT"
    )

    tasks.named<JavaCompile>(set.compileJavaTaskName) {
        options.encoding = "UTF-8"
        options.release = target.release
        options.compilerArgs.add("-nowarn")
        // 26.x servers ship Java 25 class files; that needs the JDK 25 toolchain.
        if (target.release > 21) {
            javaCompiler.set(
                javaToolchains.compilerFor {
                    languageVersion.set(JavaLanguageVersion.of(target.release))
                }
            )
        }
    }

    // Every version lands in the single plugin jar.
    tasks.named<Jar>("jar") {
        from(set.output)
    }
}

// ---------------------------------------------------------------------------
// Compilation
// ---------------------------------------------------------------------------
// A 1.8.8 server runs Java 8, so the shared code emits Java 8 bytecode.
tasks.named<JavaCompile>("compileJava") {
    options.encoding = "UTF-8"
    options.release = 8
}

// ---------------------------------------------------------------------------
// Packaging
// ---------------------------------------------------------------------------
tasks.named<Jar>("jar") {
    archiveBaseName.set("GadgetsMenu")
    // src/main/java also carries compile-time declarations of the optional plugin
    // APIs the plugin integrates with (Vault, PlayerPoints, LibsDisguises, iDisguise,
    // DecentHolograms, TokenManager, CoinsAPI, ExcellentEconomy, CloudNet) plus
    // net.minecraft.util.ARGB. They exist so the code compiles; the server supplies
    // the real ones at runtime, so none of them may ship in the jar.
    exclude(
        "de/NeonnBukkit/**",
        "de/dytanic/**",
        "de/robingrether/**",
        "eu/decentsoftware/**",
        "me/libraryaddict/**",
        "me/realized/**",
        "org/black_ixx/**",
        "su/nightexpress/**",
        "net/minecraft/util/**"
    )
    manifest {
        attributes(
            "Implementation-Title" to "GadgetsMenu",
            "Implementation-Version" to project.version
        )
    }
}

tasks.processResources {
    val tokens = mapOf("version" to project.version.toString())
    inputs.properties(tokens)
    filesMatching("plugin.yml") {
        expand(tokens)
    }
}

// ---------------------------------------------------------------------------
// runServer
// ---------------------------------------------------------------------------
tasks.named<xyz.jpenilla.runpaper.task.RunServer>("runServer") {
    minecraftVersion(providers.gradleProperty("minecraftVersion").get())
    // Paper 1.8.8 has no modern JVM gate; it runs on the JDK 21 toolchain.
    ignoreUnsupportedJvm()
}
