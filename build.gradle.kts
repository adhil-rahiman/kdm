plugins {
    kotlin("jvm") version "1.9.21"
    id("org.graalvm.buildtools.native") version "0.10.1"
    application
}

group = "dev.kdm"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.github.ajalt.clikt:clikt:4.2.2")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0")
    implementation("net.peanuuutz.tomlkt:tomlkt:0.3.7")
    implementation("io.ktor:ktor-client-core:2.3.8")
    implementation("io.ktor:ktor-client-cio:2.3.8")
    implementation("io.ktor:ktor-client-content-negotiation:2.3.8")
    implementation("io.ktor:ktor-serialization-kotlinx-json:2.3.8")
}

application {
    mainClass.set("dev.kdm.MainKt")
}

graalvmNative {
    binaries {
        named("main") {
            imageName.set("kdm")
            mainClass.set("dev.kdm.MainKt")
        }
    }
    metadataRepository {
        enabled.set(true)
    }
}
