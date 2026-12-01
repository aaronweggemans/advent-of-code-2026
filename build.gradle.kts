plugins {
    kotlin("jvm") version "2.4.21"
    application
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
