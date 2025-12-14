import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "ofir.vander.geminichatapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "ofir.vander.geminichatapp"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"


        // --- קוד מתוקן ל-Kotlin DSL ---
        val properties = Properties()
        val localPropertiesFile = project.rootProject.file("local.properties")
        if (localPropertiesFile.exists()) {
            properties.load(localPropertiesFile.inputStream())
        }

        // שליפת המפתח בצורה בטוחה
        val apiKey = properties.getProperty("apiKey") ?: ""
        buildConfigField("String", "GEMINI_API_KEY", "\"$apiKey\"")
        // ------------------------------
    }

    // הבלוק הזה יושב במקום הנכון עכשיו!
    buildFeatures {
        buildConfig = true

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

    implementation(libs.generativeai)
    implementation("com.google.guava:guava:33.0.0-jre")
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}