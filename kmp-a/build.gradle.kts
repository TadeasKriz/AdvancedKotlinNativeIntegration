plugins {
    alias(libs.plugins.kotlinMultiplatform)
}

group = "com.tadeaskriz.akni"

kotlin {
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonMain.dependencies {
            api(project(":kmp-c"))
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}
