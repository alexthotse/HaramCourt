plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.amper)
}

kotlin {
    iosX64()
    iosArm64()
    iosSimulatorArm64()
    
    sourceSets {
        commonMain.dependencies {
            implementation(projects.shared.presentation)
        }
    }
}
