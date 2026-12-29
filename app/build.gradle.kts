plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

abstract class LicenseAssets : Sync() {
    @get:OutputDirectory
    abstract val output: DirectoryProperty
}

androidComponents.onVariants { variant ->
    val licenses = tasks.register<LicenseAssets>("${variant.name}LicenseAssets") {
        from(rootDir) {
            include("LICENSE", "PROJECT.txt", "licensing/third-party/Apache-2.0.txt")
        }
        into(output)
    }
    variant.sources.assets?.addGeneratedSourceDirectory(licenses, LicenseAssets::output)
}

android {
    namespace = "com.vasmarfas.screenvigil"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.vasmarfas.screenvigil"
        minSdk = 23
        targetSdk = 37
        versionCode = 3
        versionName = "1.2"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
    lint {
        disable += setOf("DeprecatedApi", "WakelockTimeout")
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.kotlinx.coroutines.android)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}
