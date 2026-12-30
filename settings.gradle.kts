pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.10.0"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "TP-Android-Kotlin"

// Partie I : Kotlin (console)
include(":TP01", ":TP02", ":TP03")

// Partie II : Android XML
include(":TP04")
include(":TP05")
include(":TP06")
include(":TP07")
include(":TP08")
include(":TP09")
include(":TP10")
include(":TP11")
include(":TP12")
include(":TP13")
include(":TP14")
