plugins {
    id("com.android.application")
    kotlin("android")
}

// A tiny reader: it lists the children of a location of an Exponential installation and opens one of them.
// It exists to prove the client on Android (API 24+); CI builds it, it is not published.
android {
    namespace = "earth.exponential.sample"
    compileSdk = 35

    defaultConfig {
        applicationId = "earth.exponential.sample"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = rootProject.file("VERSION").readText().trim()
        // The installation the reader opens: -PexponentialBaseUrl=https://www.example.com/api/content/v1
        buildConfigField(
            "String",
            "BASE_URL",
            "\"" + (project.findProperty("exponentialBaseUrl") ?: "https://www.example.com/api/content/v1") + "\"",
        )
        buildConfigField("int", "ROOT_LOCATION", (project.findProperty("exponentialRootLocation") ?: "2").toString())
    }

    buildFeatures {
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11)
    }
}

dependencies {
    implementation(project(":client"))
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")
}
