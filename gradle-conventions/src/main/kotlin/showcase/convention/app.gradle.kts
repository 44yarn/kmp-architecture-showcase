package showcase.convention

import com.android.build.api.dsl.ApplicationExtension
import showcase.config.AndroidConfig
import showcase.util.addFeatureModuleDependencies

plugins {
    id("com.android.application")
    id("showcase.primitive.android-config")
    id("showcase.primitive.spotless")
    id("showcase.primitive.detekt")
}

pluginManager.withPlugin("com.android.application") {
    extensions.configure<ApplicationExtension> {
        namespace = AndroidConfig.applicationId

        defaultConfig {
            applicationId = AndroidConfig.applicationId
            versionCode = AndroidConfig.versionCode
            versionName = AndroidConfig.versionName
        }

        buildTypes {
            debug {
                isDebuggable = true
                isMinifyEnabled = false
            }
            release {
                isMinifyEnabled = true
                // AGP 9 fails on a missing proguard file; app/proguard-rules.pro never existed.
                proguardFiles(
                    getDefaultProguardFile("proguard-android-optimize.txt"),
                )
            }
        }

        packaging {
            resources {
                excludes += "/META-INF/{AL2.0,LGPL2.1}"
                excludes += "META-INF/versions/9/previous-compilation-data.bin"
            }
        }
    }
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    compilerOptions {
        jvmTarget.set(AndroidConfig.jvmTarget)
    }
}

addFeatureModuleDependencies()
