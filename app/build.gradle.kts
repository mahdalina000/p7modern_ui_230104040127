plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    // Plugin Compose Compiler untuk Kotlin 2.0.0+
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.0"
}

android {
    namespace = "SecureAuth"
    compileSdk = 35 // Mengikuti target SDK terbaru

    defaultConfig {
        applicationId = "id.antasari.p7modernui_230104040127"
        minSdk = 24 // Sesuai instruksi modul [cite: 24, 412]
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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

    // BAGIAN PENTING: Wajib ada agar Compose aktif
    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    // Jetpack Compose BOM (Bill of Materials)
    implementation(platform("androidx.compose:compose-bom:2024.04.01"))

    // Tambahkan baris di bawah ini jika belum ada
    implementation("com.google.android.material:material:1.12.0")

    // Untuk FragmentActivity
    implementation("androidx.fragment:fragment-ktx:1.8.2")
    // Untuk by viewModels()
    implementation("androidx.activity:activity-ktx:1.9.1")

    // Tambahkan ini untuk fitur Sidik Jari/Biometric
    implementation("androidx.biometric:biometric:1.2.0-alpha05")

    // Core Compose libraries
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")

    // Material Design 3 (Wajib untuk Praktikum 7) [cite: 5, 300]
    implementation("androidx.compose.material3:material3")

    // Icons & Activity integration
    implementation("androidx.activity:activity-compose")
    implementation("androidx.compose.material:material-icons-extended") // Untuk Fingerprint

    // Android Studio Tooling
    debugImplementation("androidx.compose.ui:ui-tooling")

    // Testing (Opsional tapi baik jika ada)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}