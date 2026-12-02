plugins {
    java
    id("xyz.jpenilla.run-paper") version "3.1.0"
}

group = "com.yapzhenyie"
version = providers.gradleProperty("projectVersion").getOrElse("1.0.0")

repositories {
    // CodeMC NMS repository — https://docs.codemc.io/faq/using-nms-repository/
    // The 1.8.8 artifact contains org.bukkit.*, net.minecraft.server.v1_8_R3.* and
    // org.bukkit.craftbukkit.v1_8_R3.*, so NMS code compiles without running BuildTools.
    maven("https://repo.codemc.io/repository/nms/") {
        name = "CodeMC-NMS"
    }
    maven("https://repo.codemc.io/repository/maven-public/") {
        name = "CodeMC"
    }
    mavenCentral()
}

dependencies {
    compileOnly("org.spigotmc:spigot:${providers.gradleProperty("spigotVersion").get()}")
    compileOnly("org.jetbrains:annotations:24.1.0")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(providers.gradleProperty("javaVersion").get().toInt())
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release = providers.gradleProperty("targetBytecode").get().toInt()
}

tasks.processResources {
    val tokens = mapOf("version" to project.version.toString())
    inputs.properties(tokens)
    filesMatching("plugin.yml") {
        expand(tokens)
    }
}

tasks.named<xyz.jpenilla.runpaper.task.RunServer>("runServer") {
    minecraftVersion(providers.gradleProperty("minecraftVersion").get())
    // Paper 1.8.8 has no modern JVM gate; verified working on JDK 21.
    ignoreUnsupportedJvm()
}
