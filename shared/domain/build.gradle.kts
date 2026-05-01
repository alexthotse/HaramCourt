plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.amper)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(libs.kotlinx.coroutines.core)
            api(libs.arrow.core)
            api(libs.koog.agents)
        }
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}
