plugins {
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.android.library)
    alias(libs.plugins.org.jetbrains.kotlin.android)
    alias(libs.plugins.androidx.navigation.safeargs)
    alias(libs.plugins.kotlinx.serialization)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
}

android {
    namespace = "com.andersenlab.easyfin.core_navigation"

    defaultConfig {
        compileSdk = Config.compile_sdk
        minSdk = Config.min_sdk

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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
        sourceCompatibility = Config.java_version
        targetCompatibility = Config.java_version
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(projects.core.coreUtility)
    implementation(projects.core.domain)

    implementation(libs.appcompat)
    implementation(libs.core.ktx)
    implementation (libs.androidx.activity.compose)
    implementation (libs.androidx.lifecycle.viewmodel.compose)

    implementation(libs.androidx.navigation.common.ktx)
    implementation(libs.androidx.navigation.fragment.ktx)
    testImplementation(libs.junit.junit)
    androidTestImplementation(libs.junit.junit)
    androidTestImplementation(libs.runner)
    androidTestImplementation(libs.androidx.junit)

    api(libs.kotlinx.serialization)
    api(libs.androidx.navigation.compose)
    api(projects.feature.transaction.api)

    // DI
    implementation(libs.hilt)
    ksp(libs.hilt.android.compiler)
    implementation(libs.androidx.hilt.navigation.compose)
}