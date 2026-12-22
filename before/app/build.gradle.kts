plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.tasks"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.tasks"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(libs.androidx.annotation)
    testImplementation(libs.junit)
}
