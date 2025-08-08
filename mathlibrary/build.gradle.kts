plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    id("com.vanniktech.maven.publish") version "0.34.0"
    signing
}

android {
    namespace = "com.example.mathlibrary"
    compileSdk = 36

    defaultConfig {
        minSdk = 25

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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}

mavenPublishing {
    publishToMavenCentral(automaticRelease = true)
    coordinates("io.github.vivek03codes", "mathlibrary", "1.0.1")

    pom {
        name.set("Math Library")
        description.set("This is a collection of maths related methods")
        inceptionYear.set("2025")
        url.set("https://github.com/vivek03codes/AndroidLIbrary/")
        licenses {
            license {
                name.set("The Apache License, Version 2.0")
                url.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
                distribution.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
            }
        }
        developers {
            developer {
                id.set("vivek03codes")
                name.set("Vivek Yadav")
                url.set("https://github.com/vivek03codes/")
            }
        }
        scm {
            url.set("https://github.com/vivek03codes/AndroidLIbrary/")
            connection.set("scm:git:git://github.com/vivek03codes/AndroidLIbrary.git")
            developerConnection.set("scm:git:ssh://git@github.com/vivek03codes/AndroidLIbrary.git")
        }
    }

    signAllPublications()
}