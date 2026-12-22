package showcase.primitive

import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import showcase.util.libs
import showcase.util.library

val testLibraries = listOf(
    "junit",
    "kotestAssertionsCore",
    "mockk",
    "truth",
    "turbine",
    "kotlinxCoroutinesTest",
)

// KMP modules (Android-KMP plugin): Android host tests use the `androidHostTest` source set.
pluginManager.withPlugin("org.jetbrains.kotlin.multiplatform") {
    extensions.configure<KotlinMultiplatformExtension> {
        sourceSets.findByName("androidHostTest")?.dependencies {
            testLibraries.forEach { implementation(project.libs.library(it)) }
        }
    }
}

// Android application modules: plain `testImplementation`.
pluginManager.withPlugin("com.android.application") {
    dependencies {
        testLibraries.forEach { add("testImplementation", libs.library(it)) }
    }
}
