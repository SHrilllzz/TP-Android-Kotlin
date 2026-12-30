plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    // Le code est celui du TP04, donc son package est conservé
    namespace = "com.example.tp04"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.tp06"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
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
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
}
