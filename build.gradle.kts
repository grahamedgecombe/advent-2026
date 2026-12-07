plugins {
    kotlin("jvm") version "2.4.21"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.google.guava:guava:33.8.0-jre")
    implementation("tools.aqua:z3-turnkey:4.14.1")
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
