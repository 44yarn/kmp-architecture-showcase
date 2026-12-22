plugins {
    id("showcase.convention.kmp-feature")
    id("dev.zacsweers.metro")
}

kotlin {
    android {
        namespace = "io.github.yarn44.kmp.showcase.feature.login"
        // The Android-KMP library plugin disables Android resources by default.
        // Compose Multiplatform resources need them to be packaged into the APK.
        androidResources {
            enable = true
        }
    }
}

// Compose Multiplatform Resources: generate a typed `Res` class for the
// string resources declared under src/commonMain/composeResources/.
compose.resources {
    publicResClass = true
    packageOfResClass = "io.github.yarn44.kmp.showcase.feature.login.resources"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(compose.components.resources)
        }
        androidMain.dependencies {
            implementation(libs.composeMaterialIconsExtended)
        }
    }
}
