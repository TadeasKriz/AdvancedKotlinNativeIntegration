plugins {
    alias(libs.plugins.kotlinMultiplatform)
}

group = "com.tadeaskriz.akni"

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "SharedKit"
            isStatic = false

            export(project(":kmp-c"))
        }
    }

    sourceSets {
        commonMain.dependencies {
            api(project(":kmp-c"))
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}
