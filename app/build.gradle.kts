plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.sourcocktails"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.sourcocktails"
        minSdk = 24
        targetSdk = 34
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
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {
    // Material Design (для красивых элементов)
    implementation("com.google.android.material:material:1.9.0")

    // ConstraintLayout (для верстки)
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // AppCompat (поддержка старых версий)
    implementation("androidx.appcompat:appcompat:1.6.1")
}