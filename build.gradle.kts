import org.jetbrains.amper.buildApi

buildscript {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

plugins {
    alias(libs.plugins.amper) apply false
}

subprojects {
    apply(plugin = "org.jetbrains.amper")
}

tasks.register("assembleAll") {
    dependsOn(gradle.includedBuilds.map { it.task(":assemble") })
}
