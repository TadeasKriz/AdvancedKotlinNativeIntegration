plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.skie)
}

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "SharedKit"
            isStatic = false
        }
    }
    
    sourceSets {
        commonMain.dependencies {
            implementation(project(":kmp-a"))
            implementation(project(":kmp-b"))
            implementation(project(":kmp-c"))
        }
    }
}
