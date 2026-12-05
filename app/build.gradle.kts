// Android Application build file

plugins {
    // Android app
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.services)
    // Firebase Crashlytics
    alias(libs.plugins.firebase.crashlytics)
    // NOTE: no Kotlin plugin here. AGP's built-in Kotlin compiles the Kotlin sources.
}

android {
    namespace = "eu.zkkn.android.kaktus"
    compileSdk = 37
    defaultConfig {
        applicationId = "eu.zkkn.android.kaktus"
        minSdk = 21
        targetSdk = 37 // Android 17
        versionCode = 55
        versionName = "1.1.0-α03"
        // Limit the packaged locales to en and cs.
        // resourceConfigurations is deprecated, but its only replacement
        // (androidResources.localeFilters) is still @Incubating in AGP 9.5.3.
        @Suppress("DEPRECATION")
        resourceConfigurations += listOf("en", "cs")
        vectorDrawables.useSupportLibrary = true
        testApplicationId = "eu.zkkn.android.kaktus.test"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
        }
        create("beta") {
            initWith(getByName("debug")) //copy properties from debug
            applicationIdSuffix = ".beta"
            // enable resources shrinking, ProGuard and PNG crunching
            isShrinkResources = true
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            isCrunchPngs = true
        }
        release {
            // enable shrinking of code and resources
            isShrinkResources = true
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    buildFeatures {
        buildConfig = true
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

    // Kotlin
    implementation(libs.kotlinx.coroutines.play.services)

    implementation(libs.core.ktx)
    implementation(libs.appcompat)
    implementation(libs.cardview)
    implementation(libs.lifecycle.runtime)
    implementation(libs.localbroadcastmanager)
    implementation(libs.constraintlayout)
    implementation(libs.work.runtime)
    // Scheduler for API 21-22, where WorkManager does not use JobScheduler (it starts at API 23)
    implementation(libs.work.gcm)
    implementation(libs.play.services.base)

    // Import the BoM for the Firebase platform
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.analytics)
    implementation(libs.firebase.config)
    implementation(libs.firebase.crashlytics)
    implementation(libs.firebase.installations)
    implementation(libs.firebase.messaging)

    testImplementation(libs.junit4)
    androidTestImplementation(libs.test.runner)
    androidTestImplementation(libs.test.rules)
    androidTestImplementation(libs.espresso.core)

}
