plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.amper)
}

kotlin {
    jvm()
    
    sourceSets {
        commonMain.dependencies {
            implementation(projects.shared.presentation)
        }
    }
}
