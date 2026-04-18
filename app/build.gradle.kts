import org.gradle.internal.impldep.bsh.commands.dir

plugins {
    alias(libs.plugins.android.application)
    id ("com.google.gms.google-services")
    id ("com.google.firebase.crashlytics")
    alias(libs.plugins.jetbrains.kotlin.android)
}



android {
    namespace = "com.vpnpro.unblockproxy.dubaivpn"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.app.fast.vpn"
        minSdk = 24
        targetSdk = 34
        versionCode = 311
        versionName = "311.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }

        //ad id's
        resValue("string", "banner_app_id", "ca-app-pub-3940256099942544/6300978111")
        resValue("string", "interstitial_app_id", "ca-app-pub-3940256099942544/1033173712")
        resValue("string", "native_app_id", "ca-app-pub-3940256099942544/2247696110")
        resValue("string", "open_ad", " ca-app-pub-3940256099942544/9257395921")
    }



    buildTypes {
        debug {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )

            buildConfigField("String", "ENVIRONMENT", "\"DEBUG\"")
            buildConfigField("String", "BASE_URL", "\"http://15.235.198.841/\"")
            buildConfigField("String", "SERVER_URL", "\"http://15.235.198.841/api/server\"")
        }

        release {
            buildConfigField("String", "ENVIRONMENT", "\"DEBUG\"")
            buildConfigField("String", "BASE_URL", "\"http://15.235.198.841/\"")
            buildConfigField("String", "SERVER_URL", "\"http://15.235.198.841/api/server\"")

            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        buildConfig = true
        viewBinding =true
        dataBinding = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    dataBinding {
        enable = true
    }
}

dependencies {
    implementation(libs.appcompat.v110)
    implementation (libs.viewpump)
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar"))))
    implementation (libs.constraintlayout.v204)
    implementation (libs.activity.ktx)
    implementation (libs.core.ktx)
    implementation (libs.activity)
    testImplementation (libs.junit.v412)
    androidTestImplementation (libs.espresso.core.v320)
    implementation (libs.appcompat.v110)
    implementation (libs.multidex)
    implementation (libs.preference)
    implementation (libs.firebase.firestore)
    implementation (libs.firebase.database)
    implementation (libs.material.v100rc02)
    implementation (libs.segmentedcontrol)
    implementation (libs.retrofit)
    implementation (libs.converter.gson)
    implementation (libs.logging.interceptor)
    implementation (libs.volley)
    implementation (libs.billing)
    implementation (libs.sdp.android)
    implementation (libs.viewpagerdotsindicator)
    implementation (libs.lottie)
    implementation (libs.ratingdialog)
    implementation (libs.facebook)
    implementation (libs.work.runtime.ktx)
    implementation (libs.lifecycle.process)
    implementation (libs.lifecycle.runtime)
    annotationProcessor (libs.lifecycle.compiler)
    implementation (libs.play.services.measurement)
    implementation (libs.applovin)
    implementation (libs.play.services.ads.lite)
    implementation (libs.play.services.ads)
    implementation(libs.paranoid.gradle.plugin)
    implementation (libs.onesignal.v500500)
    implementation (libs.lifecycle.runtime.ktx)
    implementation (libs.worldcountrydata)
    implementation (libs.firebase.analytics)
    implementation (libs.firebase.crashlytics)
    implementation (platform(libs.firebase.bom))
    implementation (libs.appcompat)
    testImplementation (libs.junit)
    androidTestImplementation (libs.ext.junit)
    androidTestImplementation (libs.espresso.core)
    implementation (libs.glide)
    implementation (libs.rippleswitch)
    implementation (libs.uipopupmenu)

    //Huawei Ads
    implementation (libs.ads.prime)
    implementation (libs.hms.push)
    implementation (libs.ads.omsdk)
    implementation (libs.hianalytics)
    implementation (libs.agconnect.core)
    implementation (libs.hmscoreinstaller)
    implementation (libs.agconnect.crash)
    implementation (libs.agconnect.apms)

}