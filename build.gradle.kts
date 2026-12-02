plugins {
    java
    id("xyz.jpenilla.run-paper") version "3.1.0"
}

group = "com.yapzhenyie"
version = providers.gradleProperty("projectVersion").getOrElse("4.24.0")

repositories {
    // CodeMC NMS repository — https://docs.codemc.io/faq/using-nms-repository/
    // Supplies the Spigot server jars whose NMS packages GadgetsMenu implements against.
    maven("https://repo.codemc.io/repository/nms/") { name = "CodeMC-NMS" }
    maven("https://repo.codemc.io/repository/maven-public/") { name = "CodeMC" }
    // paper-api: the modern Bukkit API the shared (non-NMS) code is written against.
    maven("https://repo.papermc.io/repository/maven-public/") { name = "PaperMC" }
    // PlaceholderAPI
    maven("https://repo.extendedclip.com/releases/") { name = "ExtendedClip" }
    // VaultAPI
    maven("https://jitpack.io") { name = "JitPack" }
    mavenCentral()
}

// ---------------------------------------------------------------------------
// Minecraft versions
// ---------------------------------------------------------------------------
// Each entry maps an NMS package to the Spigot jar whose internals it targets.
// GadgetsMenu ships one implementation per server version and picks at runtime.
data class McTarget(val nms: String, val mc: String, val release: Int)

val targets = listOf(
    McTarget("v1_8_R3",  "1.8.8",  8),
    McTarget("v1_12_R1", "1.12.2", 8),
    McTarget("v1_13_R2", "1.13.2", 8),
    McTarget("v1_14_R1", "1.14.4", 8),
    McTarget("v1_15_R1", "1.15.2", 8),
    McTarget("v1_16_R3", "1.16.5", 8),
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
    McTarget("v26_1_R1", "26.1",   25),
    McTarget("v26_2_R1", "26.2",   25),
    McTarget("v26_3_R1", "26.3",   25)
)

// ---------------------------------------------------------------------------
// Dependency buckets
// ---------------------------------------------------------------------------
val paperApi = "1.21.8-R0.1-SNAPSHOT"

dependencies {
    // Modern Bukkit API. paper-api and spigot-api declare the same capability, so
    // only one may be on the classpath: paper-api wins because the shared code uses
    // Registry / block.data / PlayerProfile, which plain spigot-api does not expose.
    compileOnly("io.papermc.paper:paper-api:$paperApi")

    // Paper's API surface pulls Adventure transitively; declared explicitly so
    // CustomConfiguration / PlayerManager resolve ComponentEncoder and Translatable.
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

    // Soft dependencies with real published coordinates.
    compileOnly("me.clip:placeholderapi:2.11.6") {
        isTransitive = false
    }
    // VaultAPI pom pulls an ancient org.bukkit:bukkit that collides with paper-api's
    // capability; Vault is API-only, so take the jar without its dependencies.
    compileOnly("com.github.MilkBowl:VaultAPI:1.7") {
        isTransitive = false
    }

    // org.spigotmc.event.entity (EntityMountEvent / EntityDismountEvent) ships only in
    // the Spigot server jar, not in paper-api.
    compileOnly("org.spigotmc:spigot:1.16.5-R0.1-SNAPSHOT")
}

// ---------------------------------------------------------------------------
// Source sets
// ---------------------------------------------------------------------------
// main        -> shared code, compiled against the modern API at Java 8 bytecode
// stubs       -> compile-time stand-ins for optional plugin APIs (never packaged)
// nms_<ver>   -> one source set per NMS implementation, each against its own Spigot jar
sourceSets {
    val stubSet = create("stubs") {
        java.setSrcDirs(listOf("stubs/src/main/java"))
        compileClasspath += configurations.compileClasspath.get()
    }

    main {
        // "com" is the package root: sources live at com/yapzhenyie/GadgetsMenu/...,
        // so the declared package com.yapzhenyie.GadgetsMenu resolves correctly.
        java.setSrcDirs(listOf("com", "depend"))
        // Each NMS implementation owns a separate source set and its own Spigot jar.
        java.exclude("yapzhenyie/GadgetsMenu/nms/v*/**")
        java.exclude("yapzhenyie/GadgetsMenu/nms/v26_*/**")
        compileClasspath += stubSet.output
        runtimeClasspath += stubSet.output
    }
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(providers.gradleProperty("javaVersion").get().toInt())
    }
}

// Gradle 9 resolves dependencies by JVM compatibility variant and refuses an API
// built for Java 21 when compiling at --release 8. These artefacts are compileOnly
// and never loaded by this build's own JVM, so request the Java 21 variant on the
// resolvable configurations that matter.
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

// ---------------------------------------------------------------------------
// Per-version NMS compilation
// ---------------------------------------------------------------------------
targets.forEach { target ->
    val set = sourceSets.create("nms${target.nms}") {
        // Root at "com" so the declared package resolves; then keep only this version.
        java.setSrcDirs(listOf("com"))
        java.include("yapzhenyie/GadgetsMenu/nms/${target.nms}/**")
        compileClasspath += sourceSets.main.get().output
        compileClasspath += sourceSets["stubs"].output
        compileClasspath += configurations.compileClasspath.get()
    }

    // The Spigot jars publish runtime dependencies (netty, jtracy, ...) whose Gradle
    // metadata declares newer JVM targets than the bytecode we emit. They are
    // compileOnly: nothing here is packaged or loaded at runtime, so ask Gradle for
    // the Java 21 variants regardless of --release.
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
        // 26.x servers ship Java 25 class files; that needs the JDK 25 toolchain,
        // everything else uses the project's JDK 21.
        if (target.release > 21) {
            javaCompiler.set(
                javaToolchains.compilerFor {
                    languageVersion.set(JavaLanguageVersion.of(target.release))
                }
            )
        }
    }

    // Everything lands in the single plugin jar.
    tasks.named<Jar>("jar") {
        from(set.output)
    }
}

// Shared code emits Java 8 bytecode: a 1.8.8 server runs Java 8.
tasks.named<JavaCompile>("compileJava") {
    options.encoding = "UTF-8"
    options.release = 8
}
tasks.named<JavaCompile>("compileStubsJava") {
    options.encoding = "UTF-8"
    options.release = 8
}

// ---------------------------------------------------------------------------
// Packaging
// ---------------------------------------------------------------------------
tasks.named<Jar>("jar") {
    archiveBaseName.set("GadgetsMenu")
    // plugin.yml is version-filtered by processResources into the classes dir, and the
    // remaining runtime assets ship verbatim from the repository root.
    from(".") {
        include("config.yml")
        include("songs/**", "mystery-boxes/**")
    }
    manifest {
        attributes(
            "Implementation-Title" to "GadgetsMenu",
            "Implementation-Version" to project.version
        )
    }
}

// plugin.yml lives at the repo root; stamp its ${version} into the classes output.
tasks.processResources {
    val tokens = mapOf("version" to project.version.toString())
    inputs.properties(tokens)
    duplicatesStrategy = DuplicatesStrategy.INCLUDE
    from("plugin.yml") {
        expand(tokens)
    }
}

// ---------------------------------------------------------------------------
// Parity check against the upstream release
// ---------------------------------------------------------------------------
// Drop the released jar at baseline/GadgetsMenu-<version>.jar and run
//   ./gradlew compareJar
// to diff the inventory and public API of this build against it. See tools/README.md.
tasks.register<Exec>("compareJar") {
    group = "verification"
    description = "Compare the built jar against the upstream baseline jar."
    dependsOn("jar")

    val built = tasks.named<Jar>("jar").flatMap { it.archiveFile }
    val baseline = layout.projectDirectory.file("baseline/GadgetsMenu-${project.version}.jar")

    doFirst {
        if (!baseline.asFile.exists()) {
            throw GradleException(
                "Missing ${baseline.asFile}. Put the upstream release jar there to run this check."
            )
        }
    }

    commandLine(
        "pwsh", "-NoProfile", "-File",
        layout.projectDirectory.file("tools/compare-jars.ps1").asFile.absolutePath,
        "-Original", baseline.asFile.absolutePath,
        "-Rebuilt", built.get().asFile.absolutePath
    )
}

// ---------------------------------------------------------------------------
// runServer
// ---------------------------------------------------------------------------
tasks.named<xyz.jpenilla.runpaper.task.RunServer>("runServer") {
    minecraftVersion(providers.gradleProperty("minecraftVersion").get())
    // Paper 1.8.8 has no modern JVM gate; it runs fine on the JDK 21 toolchain.
    ignoreUnsupportedJvm()
}
