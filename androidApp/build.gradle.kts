plugins {
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.amper)
}

android {
    namespace = "com.sillytavern.app"
    compileSdk = 34
    
    defaultConfig {
        minSdk = 24
        targetSdk = 34
    }
    
    buildFeatures {
        compose = true
    }
    
    composeOptions {
        kotlinCompilerExtensionVersion = "1.7.4"
    }
}

dependencies {
    implementation(projects.shared.presentation)
    implementation(libs.kotlinx.coroutines.android)
}
