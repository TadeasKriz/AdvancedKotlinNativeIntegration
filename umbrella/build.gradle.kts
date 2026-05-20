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

            export(project(":kmp-a"))
            export(project(":kmp-b"))
            export(project(":kmp-c"))
        }
    }
    
    sourceSets {
        commonMain.dependencies {
            api(project(":kmp-a"))
            api(project(":kmp-b"))
            api(project(":kmp-c"))
        }
    }
}
