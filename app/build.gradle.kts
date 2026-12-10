plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.campusfinder"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.campusfinder"
        minSdk = 26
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

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity.ktx)
    implementation(libs.constraintlayout)

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // OpenStreetMap display
    implementation("org.osmdroid:osmdroid-android:6.1.20")

    // Device location services for later lab tasks
    implementation("com.google.android.gms:play-services-location:21.4.0")
}