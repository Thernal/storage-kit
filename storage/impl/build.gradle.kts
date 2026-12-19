plugins {
    alias(libs.plugins.storagekit.kmp.library)
    alias(libs.plugins.storagekit.kmp.desktop)
}

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                implementation(projects.storage.api)
                implementation(libs.kotlinx.coroutines.core)
                implementation(libs.datastore.preferences.core)
                implementation(libs.okio)
            }
        }
        commonTest {
            dependencies {
                implementation(projects.storage.testing)
            }
        }
    }
}
