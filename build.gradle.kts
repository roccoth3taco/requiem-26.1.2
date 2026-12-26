plugins {
    kotlin("jvm") version "2.4.10"
    id("net.neoforged.moddev") version "2.0.141"
}

group = "dev.pokesmells.requiem"
version = "0.1.3+26.1.2"

repositories {
    mavenCentral()
    maven("https://thedarkcolour.github.io/KotlinForForge/")
    maven("https://api.modrinth.com/maven") { content { includeGroup("maven.modrinth") } }
}

neoForge {
    version = "26.1.2.112"
    runs {
        create("client") { client() }
        create("server") { server() }
    }
    mods { create("requiem_cinematics") { sourceSet(sourceSets.main.get()) } }
}

dependencies {
    implementation("thedarkcolour:kotlinforforge-neoforge:6.5.0")
    implementation("maven.modrinth:fzzy-config:0.7.7+26.1+neoforge")
}

kotlin { jvmToolchain(25) }
