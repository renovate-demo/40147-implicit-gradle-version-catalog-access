plugins {
    kotlin("jvm") version projectLibs.versions.kotlin.get()
    id("org.springframework.boot") version projectLibs.versions.springBoot
    id("io.gitlab.arturbosch.detekt") version projectLibs.versions.detekt.get()
}

detekt {
    toolVersion = projectLibs.versions.detekt.get()
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter-api:${projectLibs.versions.junit.jupiter.get()}")
    testImplementation("org.junit.jupiter:junit-jupiter-engine:${projectLibs.versions.junit.jupiter.get()}")
}
