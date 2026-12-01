plugins {
    kotlin("jvm") version "2.4.21"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

application {
    mainClass = "com.grahamedgecombe.advent2026.AdventKt"
}

tasks.test {
    useJUnitPlatform()
}
