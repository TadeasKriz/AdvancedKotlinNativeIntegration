plugins {
    alias(libs.plugins.kotlinMultiplatform)
}

group = "com.tadeaskriz.akni"

kotlin {
    iosArm64()
    iosSimulatorArm64()
}
