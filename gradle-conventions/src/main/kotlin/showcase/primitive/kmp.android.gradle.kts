package showcase.primitive

import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import showcase.config.AndroidConfig
import showcase.util.libs
import showcase.util.library

// AGP 9 does not support `org.jetbrains.kotlin.multiplatform` + `com.android.library`.
// KMP library modules use the Android-KMP library plugin and configure the
// Android target through `kotlin { android { ... } }`.
plugins {
    id("org.jetbrains.kotlin.multiplatform")
    id("com.android.kotlin.multiplatform.library")
}

extensions.configure<KotlinMultiplatformExtension> {
    // The namespace is set by each module (`kotlin { android { namespace = ... } }`).
    android {
        compileSdk {
            version = release(AndroidConfig.compileSdk) {
                minorApiLevel = AndroidConfig.compileSdkMinor
            }
        }
        minSdk = AndroidConfig.minSdk

        // Unit tests are opt-in with the new plugin.
        withHostTest {}

        compilerOptions {
            jvmTarget.set(AndroidConfig.jvmTarget)
            freeCompilerArgs.addAll(
                "-opt-in=kotlin.RequiresOptIn",
                "-opt-in=kotlinx.coroutines.ExperimentalCoroutinesApi",
            )
        }
    }

    sourceSets.apply {
        getByName("androidMain") {
            dependencies {
                implementation(libs.library("androidxCoreKtx"))
                implementation(libs.library("lifecycleRuntimeKtx"))
            }
        }
    }
}
