plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.stocksaathi"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.stocksaathi"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    // One fixed key for every build, so a newer APK installs OVER the old app and keeps your data.
    signingConfigs {
        create("stocksaathi") {
            storeFile = file("../stocksaathi.jks")
            storePassword = "stocksaathi123"
            keyAlias = "stocksaathi"
            keyPassword = "stocksaathi123"
        }
    }
    buildTypes {
        debug { signingConfig = signingConfigs.getByName("stocksaathi") }
        release {
            signingConfig = signingConfigs.getByName("stocksaathi")
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.activity:activity-ktx:1.9.3")
    implementation("androidx.webkit:webkit:1.12.1")
}
