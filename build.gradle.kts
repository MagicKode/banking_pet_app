import com.android.build.gradle.BaseExtension
import com.android.build.gradle.api.AndroidBasePlugin
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinJvmCompile
import io.gitlab.arturbosch.detekt.extensions.DetektExtension
import io.gitlab.arturbosch.detekt.Detekt

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.org.jetbrains.kotlin.android) apply false
    alias(libs.plugins.androidx.navigation.safeargs) apply false
    alias(libs.plugins.androidx.navigation.safeargs.kotlin) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.compose.compiler) apply false
    alias(libs.plugins.detekt)
    alias(libs.plugins.kotlinx.serialization) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.ksp) apply false
}

subprojects {
    project.plugins.configure(project)
    project.tasks.withType<KotlinJvmCompile>().configureEach {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }

    plugins.apply(rootProject.libs.plugins.detekt.get().pluginId)
    dependencies {
        add("detektPlugins", rootProject.libs.detekt.cli)
        add("detektPlugins", rootProject.libs.detekt.formatting)
    }

    project.extensions.configure<DetektExtension> {
        config.from("$rootDir/config/detekt/detekt.yml")
        buildUponDefaultConfig = true
        autoCorrect = true
        allRules = false
        parallel = true

        source.setFrom("src/main/java", "src/main/kotlin")
    }

    project.tasks.withType<Detekt> {
        reports {
            html.required.set(false)
            html.outputLocation.set(file("${rootProject.projectDir}/reports/detekt/detekt.html"))
            xml.required.set(false)
            txt.required.set(false)
        }
        ignoreFailures = false
    }
}

fun PluginContainer.configure(project: Project) {
    whenPluginAdded {
        if (this is AndroidBasePlugin) {
            project.extensions
                .getByType<BaseExtension>()
                .apply {
                    applyAndroidCommons()
                }
        }
    }
}

fun BaseExtension.applyAndroidCommons() {
    compileSdkVersion(Config.compile_sdk)
    defaultConfig {
        minSdk = Config.min_sdk
        targetSdk = Config.target_sdk
    }
    compileOptions {
        sourceCompatibility = Config.java_version
        targetCompatibility = Config.java_version
    }

    buildFeatures.buildConfig = true
    buildFeatures.viewBinding = true
}

allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}

tasks.register<Copy>("installGitPrePushHook") {
    if (!File(rootProject.rootDir, ".git/hooks/pre-push").exists()) {
        from("${rootProject.rootDir}/pre-push")
        into("${rootProject.rootDir}/.git/hooks/")
        println("✅ Pre-push hook installed successfully!")
    }
}

tasks.findByPath(":app:preBuild")?.dependsOn?.add(tasks.getByName("installGitPrePushHook"))
