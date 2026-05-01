plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.amper)
}

kotlin {
    js {
        browser()
        nodejs()
    }
    
    sourceSets {
        commonMain.dependencies {
            implementation(projects.shared.presentation)
        }
    }
}
