import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar

plugins {
    id("java-library")
    id("io.papermc.paperweight.userdev") version "2.0.0-beta.23"
    id("com.gradleup.shadow") version "9.4.1"
    id("xyz.jpenilla.run-paper") version "3.0.2"
}

repositories {
    mavenCentral()
    maven { url = uri("https://repo.papermc.io/repository/maven-public/") }
    maven { url = uri("https://repo.dmulloy2.net/repository/public/") }
    maven { url = uri("https://oss.sonatype.org/content/groups/public/") }
    maven { url = uri("https://repo.extendedclip.com/content/repositories/placeholderapi/") }
    maven { url = uri("https://repo.purpurmc.org/#/snapshots/") }
    maven { url = uri("https://repo.codemc.io/repository/nms/") }
    maven { url = uri("https://jitpack.io") }
    maven { url = uri("https://maven.citizensnpcs.co/repo") }
    maven { url = uri("https://repo.gravemc.net/releases/") }
    maven { url = uri("https://repo.codemc.io/repository/maven-releases/") }
    maven { url = uri("https://repo.codemc.io/repository/maven-snapshots/") }
    maven { url = uri("https://repo.alessiodp.com/releases/") }
}

dependencies {
    paperweight.paperDevBundle("26.4.build.+")
    compileOnly(files("lib/NontageLib-1.0-SNAPSHOT.jar"))
    compileOnly("com.google.code.gson:gson:2.11.0")
    compileOnly("com.github.LeonMangler:PremiumVanishAPI:2.9.18-2")
    compileOnly("com.github.retrooper:packetevents-spigot:2.9.1")
    compileOnly("net.luckperms:api:5.5")
    compileOnly("me.clip:placeholderapi:2.11.6")
    compileOnly("com.comphenix.protocol:ProtocolLib:5.3.0")
    compileOnly("net.citizensnpcs:citizens-main:2.0.39-SNAPSHOT")
    compileOnly("com.github.MilkBowl:VaultAPI:1.7") {
        exclude(group = "org.bukkit", module = "bukkit")
    }

//    implementation("dev.iiahmed:ModernDisguise:4.8")
//    implementation("top.nontage:jniil:1.0.0")
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(25)
}

tasks {
    val copyPlugin = register<Copy>("copyPlugin") {
        dependsOn(shadowJar)
        from(shadowJar.get().archiveFile)
        into("D:\\minecraft-servers\\survival-26.4\\plugins")
    }

    named<ShadowJar>("shadowJar") {
        archiveClassifier.set("")
        minimize {
            exclude(dependency("com.squareup.okhttp3:.*"))
            exclude(dependency("com.fasterxml.jackson..*:.*"))
            exclude(dependency("org.slf4j:.*"))
        }
    }

    build {
        dependsOn(shadowJar)
        finalizedBy(copyPlugin)
    }

    runServer {
        minecraftVersion("26.4")
        jvmArgs("-Xms2G", "-Xmx2G", "-Dcom.mojang.eula.agree=true")
    }
}