plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.sqldelight)
}

kotlin {
    androidLibrary {
        namespace = "shemees.dev.shared"
        compileSdk = 36
        minSdk = 24
    }

    val xcfName = "sharedKit"
    iosX64 {
        binaries.framework {
            baseName = xcfName
        }
    }

    iosArm64 {
        binaries.framework {
            baseName = xcfName
        }
    }

    iosSimulatorArm64 {
        binaries.framework {
            baseName = xcfName
        }
    }

    sourceSets {
        commonMain.dependencies {
            // Koin for Dependency Injection
            implementation(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)

            // Ktor for Networking
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.logging)

            // Coroutines
            implementation(libs.kotlinx.coroutines.core)

            // SQLDelight for Database
            implementation(libs.sqldelight.runtime)
            implementation(libs.sqldelight.coroutines.extensions)

            // Coil for Image Loading
            implementation(libs.coil.compose.core)
            implementation(libs.coil.network.ktor)

            // PreCompose for KMP ViewModel
            implementation(libs.precompose)
        }

        androidMain.dependencies {
            // Ktor Engine
            implementation(libs.ktor.client.cio)
            // SQLDelight Driver
            implementation(libs.sqldelight.android.driver)
        }

        iosMain.dependencies {
            // Ktor Engine
            implementation(libs.ktor.client.darwin)
            // SQLDelight Driver
            implementation(libs.sqldelight.native.driver)
        }
    }
}

sqldelight {
    databases {
        create("GameIoDatabase") {
            packageName.set("shemees.dev.shared.cache")
        }
    }
}
