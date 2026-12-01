plugins { kotlin("multiplatform") }

repositories { mavenCentral() }

kotlin {
    iosArm64()
    iosSimulatorArm64()

    export {
        swift {
            moduleName = "Shared"
            rootPackage = "demo"
            xcodeIntegration { }
        }
    }

    sourceSets.commonMain.dependencies {
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
    }
}
