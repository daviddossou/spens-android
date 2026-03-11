plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "me.spens.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "me.spens.app"
        minSdk = 28
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        debug {
            applicationIdSuffix = ".debug"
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
        viewBinding = true
        buildConfig = true
    }
}

// Build config flags — flip USE_LOCAL_SERVER=true to point at 10.0.2.2:3000 (emulator)
android.defaultConfig.buildConfigField("boolean", "USE_LOCAL_SERVER", "false")
android.buildTypes.getByName("debug").buildConfigField("boolean", "USE_LOCAL_SERVER", "false")


dependencies {
    // Hotwire Native Android — published as two separate artifacts on Maven Central
    implementation("dev.hotwire:navigation-fragments:1.1.0")
    implementation("dev.hotwire:core:1.1.0")

    // AndroidX core
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.activity:activity-ktx:1.9.3")
    implementation("androidx.fragment:fragment-ktx:1.8.5")

    // Navigation component (required by hotwire-native-android)
    implementation("androidx.navigation:navigation-fragment-ktx:2.8.4")
    implementation("androidx.navigation:navigation-ui-ktx:2.8.4")

    // WebKit for WebView compatibility
    implementation("androidx.webkit:webkit:1.12.1")

    // Material design
    implementation("com.google.android.material:material:1.12.0")

    // ConstraintLayout (used in activity_main.xml)
    implementation("androidx.constraintlayout:constraintlayout:2.2.0")

    // Lifecycle
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.7")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
}
