package showcase.primitive

import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import showcase.util.libs
import showcase.util.library

// Timber is Android-only: `androidMain` for KMP modules, `implementation` for the app.
pluginManager.withPlugin("org.jetbrains.kotlin.multiplatform") {
    extensions.configure<KotlinMultiplatformExtension> {
        sourceSets.findByName("androidMain")?.dependencies {
            implementation(project.libs.library("timber"))
        }
    }
}
pluginManager.withPlugin("com.android.application") {
    dependencies {
        add("implementation", libs.library("timber"))
    }
}
