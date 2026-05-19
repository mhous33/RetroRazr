plugins {
    alias(libs.plugins.android.application)

    alias(libs.plugins.legacy.kapt)
}

android {
    namespace = "com.mhous33.retrorazr"
    compileSdk { version = release(36) { minorApiLevel = 1 } }

    defaultConfig {
        applicationId = "com.mhous33.retrorazr"
        minSdk = 30
        targetSdk = 36
        // versionCode = 1
        versionCode = 10000029
        // versionName = "1.0"
        versionName = "1.00.00029"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures { dataBinding = true }
}

base {
    archivesName = "${android.defaultConfig.applicationId}-${android.defaultConfig.versionCode}"
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)

    implementation(project.dependencies.platform(libs.koin.bom))
    implementation(libs.koin.android)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}
