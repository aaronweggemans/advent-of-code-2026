plugins {
    kotlin("jvm") version "2.4.21"
    application
}

dependencies {
    implementation("io.ktor:ktor-client-core:3.6.2")
    implementation("io.ktor:ktor-client-cio:3.6.2")
}

kotlin {
    jvmToolchain(25)

    sourceSets["main"].apply {
        kotlin.srcDir("src")
    }
}

application {
    mainClass.set("MainKt")
}
