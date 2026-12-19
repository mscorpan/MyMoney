plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// versionCode = GitHub run number + 10 (the old hand-built APKs went up to 5)
val vCode = (project.findProperty("versionCode") as String?)?.toInt() ?: 10
val vName = (project.findProperty("versionName") as String?) ?: "2.0.$vCode"

android {
    // Same id and signing key as the earlier «Бухгалтерия» APKs, so MyMoney installs over them and keeps the data.
    namespace = "md.scorpan.buhgalteria"
    compileSdk = 34

    defaultConfig {
        applicationId = "md.scorpan.buhgalteria"
        minSdk = 26
        targetSdk = 34
        versionCode = vCode
        versionName = vName
        buildConfigField("String", "UPDATE_REPO", "\"mscorpan/mymoney\"")
    }

    signingConfigs {
        create("release") {
            // Keystore comes from the repository secrets MYMONEY_KEYSTORE (base64) and MYMONEY_KS_PASS
            storeFile = file(System.getenv("MYMONEY_KS_FILE") ?: "../mymoney.jks")
            storePassword = System.getenv("MYMONEY_KS_PASS")
            keyAlias = "buhgalteria"
            keyPassword = System.getenv("MYMONEY_KS_PASS")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("release")
        }
    }

    buildFeatures { buildConfig = true }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    testImplementation("junit:junit:4.13.2")
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
}
