plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

val buildNum: String = System.getenv("GITHUB_RUN_NUMBER") ?: "local"

android {
    namespace = "com.cortecaja.app"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.cortecaja.app"
        minSdk = 29
        targetSdk = 34
        versionCode = buildNum.toIntOrNull() ?: 1
        versionName = "CorteDeCaja-$buildNum"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.webkit:webkit:1.11.0")
}
