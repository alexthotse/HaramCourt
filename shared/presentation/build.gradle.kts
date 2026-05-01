plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.amper)
    alias(libs.plugins.kotlin.compose)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.shared.application)
            implementation(libs.compose.material3)
            implementation(libs.kotlinx.coroutines.core)
        }
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}
