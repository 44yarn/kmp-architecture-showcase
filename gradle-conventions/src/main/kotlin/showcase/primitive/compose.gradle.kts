package showcase.primitive

import com.android.build.api.dsl.ApplicationExtension
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import showcase.util.libs
import showcase.util.library

plugins {
    id("org.jetbrains.kotlin.plugin.compose")
}

// Android application module: plain Gradle configurations.
pluginManager.withPlugin("com.android.application") {
    extensions.configure<ApplicationExtension> {
        buildFeatures {
            compose = true
        }
    }

    dependencies {
        add("implementation", platform(libs.library("composeBom")))
        add("androidTestImplementation", platform(libs.library("composeBom")))

        add("implementation", libs.library("composeAnimation"))
        add("implementation", libs.library("composeFoundation"))
        add("implementation", libs.library("composeMaterial3"))
        add("implementation", libs.library("composeUi"))
        add("implementation", libs.library("composeUiGraphics"))
        add("implementation", libs.library("composeUiToolingPreview"))
        add("implementation", libs.library("activityCompose"))
        add("implementation", libs.library("lifecycleRuntimeCompose"))
        add("implementation", libs.library("lifecycleViewmodelCompose"))
        add("implementation", libs.library("navigationCompose"))

        add("debugImplementation", libs.library("composeUiTooling"))
        add("debugImplementation", libs.library("composeUiTestManifest"))
    }
}

// KMP library module: the Android-KMP plugin has no top-level configurations,
// so the Jetpack Compose dependencies go to the `androidMain` source set.
pluginManager.withPlugin("org.jetbrains.kotlin.multiplatform") {
    extensions.configure<KotlinMultiplatformExtension> {
        sourceSets.findByName("androidMain")?.dependencies {
            implementation(project.dependencies.platform(project.libs.library("composeBom")))

            implementation(project.libs.library("composeAnimation"))
            implementation(project.libs.library("composeFoundation"))
            implementation(project.libs.library("composeMaterial3"))
            implementation(project.libs.library("composeUi"))
            implementation(project.libs.library("composeUiGraphics"))
            implementation(project.libs.library("composeUiToolingPreview"))
            implementation(project.libs.library("activityCompose"))
            implementation(project.libs.library("lifecycleRuntimeCompose"))
            implementation(project.libs.library("lifecycleViewmodelCompose"))
            implementation(project.libs.library("navigationCompose"))
        }
    }

    // Debug-only tooling for Compose Preview (the Android-KMP plugin has no build types).
    dependencies {
        add("androidRuntimeClasspath", libs.library("composeUiTooling"))
    }
}
