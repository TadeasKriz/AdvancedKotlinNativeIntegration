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
        }
    }
}
