plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.femgoproject"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.femgoproject"
        minSdk = 24
        targetSdk = 36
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
    // Aapki standard dependencies
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // Google Maps aur Location Services
    implementation("com.google.android.gms:play-services-maps:18.2.0")
    implementation("com.google.android.gms:play-services-location:21.0.1")

    // *************************************************************
    // SECTION 3: WEB SERVICES / API INTEGRATION LIBRARIES (RETROFIT)
    // *************************************************************
    // Retrofit: Network requests handle karne ke liye
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    // Gson Converter: JSON data ko Java objects mein badalne ke liye
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    // *************************************************************

    // Test dependencies
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
