import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    // AGP 9 provides built-in Kotlin support, so the standalone kotlin-android
    // plugin is no longer applied. No kapt is needed (data binding is handled by
    // AGP and there are no kapt annotation processors).
    alias(libs.plugins.android.application)
}

android {
    flavorDimensions += listOf("mode", "store")

    val showSystemBarsEnv = System.getenv("SHOW_SYSTEM_BARS") ?: "false"
    val showSystemBars = if (showSystemBarsEnv == "true") "true" else "false"

    productFlavors {
        create("dev") {
            dimension = "mode"
            applicationId = "live.shahin.dev"
            resValue("string", "app_name", "SHAHIN dev")
            buildConfigField("String", "PWA_URL", "\"https://my.shahin.live\"")
            buildConfigField("boolean", "SHOW_SYSTEM_BARS", showSystemBars)
        }
        create("prod") {
            dimension = "mode"
            applicationId = "live.shahin"
            resValue("string", "app_name", "SHAHIN")
            buildConfigField("String", "PWA_URL", "\"https://my.shahin.live\"")
            buildConfigField("boolean", "SHOW_SYSTEM_BARS", showSystemBars)
        }

        // Store channel. `direct` is the shahin.live download and sells plans
        // through Zibal. `bazaar` and `myket` sell nothing: both stores allow
        // only their own billing for a subscription like Shahin's, so those
        // builds carry no billing SDK and the web panel hides every purchase.
        // Variants: devDirectDebug, prodBazaarRelease, prodMyketRelease, ...
        create("direct") {
            dimension = "store"
            buildConfigField("String", "STORE_CHANNEL", "\"direct\"")
        }
        create("bazaar") {
            dimension = "store"
            buildConfigField("String", "STORE_CHANNEL", "\"bazaar\"")
        }
        create("myket") {
            dimension = "store"
            buildConfigField("String", "STORE_CHANNEL", "\"myket\"")
        }
    }

    // Release signing is omitted from this public context snapshot.

    namespace = "live.shahin"
    compileSdk = 36

    defaultConfig {
        minSdk = 24
        targetSdk = 36
        // CI passes -PappVersionCode / -PappVersionName (pipeline-derived); local builds fall back
        versionCode = (project.findProperty("appVersionCode") as? String)?.toIntOrNull() ?: 14
        versionName = (project.findProperty("appVersionName") as? String) ?: "0.0.14"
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
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildFeatures {
        dataBinding = true
        viewBinding = true
        buildConfig = true
        resValues = true
    }
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_21
    }
}

dependencies {
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.work.runtime.ktx)
    implementation(libs.retrofit)
    implementation(libs.converterGson)
    implementation(libs.okhttp)
    implementation(libs.analytics)
    implementation(libs.material)
    implementation(libs.play.services.auth)
    implementation(libs.logging.interceptor)
    implementation(libs.androidx.fragment)
    implementation(libs.androidx.swiperefreshlayout)
    implementation(libs.lottie)
    implementation(libs.dotsindicator)

    testImplementation(libs.junit)
}
