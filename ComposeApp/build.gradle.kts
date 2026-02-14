plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.composeHotReload)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.androidKotlinMultiplatformLibrary)
}

kotlin {
    androidLibrary{
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        namespace = "shemees.dev.gameio.ComposeApp"
        experimentalProperties ["android.experimental.kmp.enableAndroidResources"] = true

    }
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }
    sourceSets {
        androidMain.dependencies {
            implementation(compose.preview)
            implementation(libs.androidx.activity.compose)
            implementation(libs.ktor.client.okhttp)
            implementation(libs.androidx.core.ktx)
            implementation(libs.androidx.appcompat)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
        }
        val commonMain by getting {
            dependencies {
                api(projects.designSystem)
                implementation(compose.runtime)
                implementation(compose.foundation)
                implementation(compose.material3)
                implementation(compose.materialIconsExtended)
                implementation(compose.ui)
                implementation(compose.components.resources)
                implementation(compose.components.uiToolingPreview)
                implementation(libs.androidx.lifecycle.viewmodelCompose)
                implementation(libs.androidx.lifecycle.runtimeCompose)

                implementation(libs.bundles.koin)
                implementation(libs.bundles.ktor)
                implementation(libs.bundles.coroutines)
                implementation(libs.bundles.serialization)
                implementation(libs.bundles.datetime)

                implementation(libs.jetbrains.navigation3.ui)
                implementation(libs.jetbrains.lifecycle.viewmodel.nav3)
                implementation(libs.jetbrains.lifecycle.viewmodel)

                // supabase
                implementation(libs.postgrest.kt)
                implementation(libs.storage.kt)
                implementation(libs.auth.kt)
                implementation(libs.functions.kt)

                //coil
                implementation(libs.coil.compose)
                implementation(libs.coil.network.ktor)

                implementation(libs.filekit.dialogs.compose)

                //filekit
                implementation("io.github.vinceglb:filekit-dialogs-compose:0.12.0")
                implementation(libs.filekit.coil)
                implementation(libs.androidx.material3.adaptive)
                implementation(libs.androidx.material3.adaptive.nav3)
            }
        }
        val iosMain by creating {
            dependencies {
                implementation(libs.ktor.client.darwin)
            }
        }
        val iosArm64Main by getting
        val iosSimulatorArm64Main by getting

        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}
