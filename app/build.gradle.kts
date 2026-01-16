plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "id.antasari.p5datasave_230104040058"
    compileSdk = 34

    defaultConfig {
        applicationId = "id.antasari.p5datasave_230104040058"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        vectorDrawables.useSupportLibrary = true
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.14"
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    // Compose BOM (mengatur semua versi Compose)
    implementation(platform("androidx.compose:compose-bom:2024.10.01"))

    // Core Android
    implementation("androidx.core:core-ktx:1.13.1")

    // AppCompat & Material Components (penting untuk resource theme XML)
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.9.0")

    // Activity / Compose
    implementation("androidx.activity:activity-compose:1.9.3")

    // Compose UI + Material 3 (versi dikontrol oleh BOM)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")

    // Material icons (extended)
    implementation("androidx.compose.material:material-icons-extended")

    // FOUNDATION (penting: weight, layout helpers, insets, etc.)
    implementation("androidx.compose.foundation:foundation")

    // ui-text (KeyboardOptions / KeyboardType)
    implementation("androidx.compose.ui:ui-text")

    // runtime-saveable -> rememberSaveable
    implementation("androidx.compose.runtime:runtime-saveable")

    // Navigation & Lifecycle
    implementation("androidx.navigation:navigation-compose:2.8.3")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.6")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.6")

    // Debug tools
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
