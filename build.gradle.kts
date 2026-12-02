plugins {
    kotlin("android") version "1.9.0"
    kotlin("kapt" ) version "1.9.0"
    android.application
    com.google.devtools.kotlin.kapt
}

android {
    compileSdk 34

    defaultConfig {
        applicationId "com.voicecloner.ai"
        minSdk 21
        targetSdk 34
        versionCode 1
        versionName "1.0"

        multiDexEnabled true
    }

    compileOptions {
        sourceCompatibility JavaVersion.VERSION_1_8
        targetCompatibility JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }

    buildTypes {
        release {
            minifyEnabled false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
        debug {
            signingConfig debug
        }
    }

    namespace "com.voicecloner.ai"
}

dependencies {
    implementation "org.jetbrains.kotlin:kotlin-stdlib-jdk8"
    implementation "androidx.core:core-ktx:1.13.0"
    implementation "androidx.lifecycle:lifecycle-runtime-ktx:2.8.0"
    implementation "androidx.activity:activity-ktx:1.7.2"
    implementation "androidx.compose.compose-bom:bom:2024.05.00"
    implementation "androidx.compose.ui:ui"
    implementation "androidx.compose.ui:ui-graphics"
    implementation "androidx.compose.ui:ui-tooling"
    implementation "androidx.compose.material3:material3"
    implementation "com.squareup.retrofit2:retrofit:2.11.0"
    implementation "com.squareup.retrofit2:converter-gson:2.11.0"
    implementation "androidx.room:room-ktx:2.6.1"
    implementation "com.github.ybq:SmoothProgressBar:1.1.0"
    implementation "androidx.multidex:multidex:2.0.1"
    implementation "androidx.lifecycle:lifecycle-livedata-ktx:2.8.0"
    implementation "androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.0"
    implementation "com.google.android.gms:play-services-auth:20.3.0"
    debugImplementation "androidx.multidex:multidex:2.0.1"
}