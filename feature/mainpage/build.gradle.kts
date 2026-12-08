plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.org.jetbrains.kotlin.android)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlinx.serialization)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
}

android {
    namespace = "com.andersenlab.easyfin.mainpage"
}

dependencies {
    implementation(projects.uikit)
    implementation(projects.core.coreUtility)
    implementation(projects.core.coreNavigation)
    implementation(projects.feature.account.api)
    implementation(projects.feature.account.impl)
    implementation(projects.feature.products.impl)
    api(projects.feature.card.api)
    implementation(projects.core.data)
    implementation(projects.core.domain)
    implementation(projects.feature.transaction.api)

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.material)
    implementation(libs.androidx.ui.tooling.preview)

    implementation(libs.timber)

    implementation(libs.core.ktx)
    implementation(libs.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    implementation(libs.androidx.ui)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.ui.tooling)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.navigation.common.ktx)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.coil.compose)
    implementation(libs.coil.svg)

    implementation(libs.androidx.hilt.navigation.compose)

    // DI
    implementation(libs.hilt)
    ksp(libs.hilt.android.compiler)
}