@file:Suppress("UnstableApiUsage")

plugins {
    id("com.android.application")
    alias(libs.plugins.org.jetbrains.kotlin.android)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlinx.serialization)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
}

android {
    namespace = "com.andersenlab.easyfin"
    defaultConfig {
        applicationId = "com.andersenlab.easyfin"
        minSdk = Config.min_sdk
        compileSdk = Config.compile_sdk
        targetSdk = Config.target_sdk
        versionCode = 1
        versionName = "1.0-${System.getenv("VERSION_SHA")}"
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
    buildFeatures {
        viewBinding = true
        compose = true
    }
    compileOptions {
        sourceCompatibility = Config.java_version
        targetCompatibility = Config.java_version
    }
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(projects.core.coreNavigation)
    implementation(projects.core.coreUtility)
    implementation(projects.uikit)
    implementation(projects.datastore)
    implementation(projects.feature.welcomescreen)
    implementation(projects.feature.authorization)
    implementation(projects.feature.mainpage)
    implementation(projects.feature.profile.impl)
    implementation(projects.feature.otp)
    implementation(projects.feature.logout)
    implementation(projects.core.data)
    implementation(projects.core.domain)
    implementation(projects.feature.card.impl)
    implementation(projects.feature.account.impl)

    implementation(libs.timber)

    implementation(libs.androidx.core.splashscreen)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.kirich1409.viewbindingpropertydelegate.full)
    implementation(libs.androidx.navigation.common.ktx)

    implementation(libs.androidx.lifecycle.viewmodel.ktx)

    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.androidx.ui)
    implementation(libs.androidx.runtime.livedata)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.ui.tooling)
    debugImplementation(libs.ui.test.manifest)
    implementation(libs.androidx.activity.compose)

    implementation(libs.retrofit)
    implementation(libs.converter.gson)
    implementation(libs.logging.interceptor)

    implementation(libs.androidx.room.ktx)
    implementation(libs.androidx.room.runtime)
    ksp(libs.androidx.room.compiler)

    implementation(libs.timber)

    testImplementation(libs.junit.jupiter.api)
    androidTestImplementation(libs.runner)
    androidTestImplementation(libs.junit.ktx)
    androidTestImplementation(libs.espresso.core)

    // DI
    implementation(libs.hilt)
    ksp(libs.hilt.android.compiler)

    implementation(libs.kotlinx.serialization)
    implementation(libs.androidx.navigation.compose)
}
