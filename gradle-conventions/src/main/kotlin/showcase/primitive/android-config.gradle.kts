package showcase.primitive

import com.android.build.api.dsl.ApplicationExtension
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile
import showcase.config.AndroidConfig

/**
 * Primitive plugin that applies the baseline Android application configuration:
 * `compileSdk`, `minSdk`, `targetSdk`, and Java/Kotlin JVM settings.
 */
pluginManager.withPlugin("com.android.application") {
    extensions.configure<ApplicationExtension> {
        compileSdk {
            version = release(AndroidConfig.compileSdk) {
                minorApiLevel = AndroidConfig.compileSdkMinor
            }
        }

        defaultConfig {
            minSdk = AndroidConfig.minSdk
            targetSdk = AndroidConfig.targetSdk
            testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }

        compileOptions {
            sourceCompatibility = AndroidConfig.javaVersion
            targetCompatibility = AndroidConfig.javaVersion
        }
    }
}

tasks.withType<KotlinCompile>().configureEach {
    compilerOptions {
        jvmTarget.set(AndroidConfig.jvmTarget)
    }
}
