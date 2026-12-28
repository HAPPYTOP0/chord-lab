plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.chordlab"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.chordlab"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    // misma firma en cada compilación, para actualizar sin desinstalar
    signingConfigs {
        getByName("debug") {
            storeFile = file("chordlab.keystore")
            storePassword = "android"
            keyAlias = "chordlab"
            keyPassword = "android"
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}
