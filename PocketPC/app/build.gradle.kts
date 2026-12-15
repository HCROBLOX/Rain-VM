plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.pocketpc.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.pocketpc.app"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // Ký bằng khóa debug để APK cài được ngay mà không cần tạo keystore.
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }

    // Không nén wasm/bin/js để nạp nhanh hơn khi khởi động.
    androidResources {
        noCompress += listOf("wasm", "bin", "js", "woff2")
    }
}

dependencies {
    implementation("androidx.webkit:webkit:1.11.0")
}
