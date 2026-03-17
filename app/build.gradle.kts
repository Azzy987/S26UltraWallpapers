plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    alias(libs.plugins.ksp)
    id("dagger.hilt.android.plugin")
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.google.gms.google.services)
}


android {
    namespace = "com.droidates.s26ultrawallpapers"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.droidates.s26ultrawallpapers"
        minSdk = 28
        targetSdk = 36
        versionCode = 3
        versionName = "1.3"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
        
        // Enable resource optimization - use androidResources.localeFilters instead
        androidResources {
            localeFilters += setOf("en", "es")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            // Ultra-aggressive optimizations for maximum app size and performance optimization
            isDebuggable = false
            isJniDebuggable = false
            isPseudoLocalesEnabled = false
            isEmbedMicroApp = false
            
            // Generate debug symbols for crash reporting and Play Console
            ndk {
                debugSymbolLevel = "FULL"
            }
            
            
            // Additional build optimizations
            versionNameSuffix = ""
            enableUnitTestCoverage = false
            enableAndroidTestCoverage = false
            
            // Ultra-aggressive size optimizations
            packaging {
                resources {
                    excludes += listOf(
                        "/META-INF/{AL2.0,LGPL2.1}",
                        "/META-INF/DEPENDENCIES",
                        "/META-INF/LICENSE*",
                        "/META-INF/license*",
                        "/META-INF/NOTICE*",
                        "/META-INF/notice*",
                        "/META-INF/ASL2.0",
                        "/META-INF/*.kotlin_module",
                        "/META-INF/MANIFEST.MF",
                        "/META-INF/maven/**",
                        "/META-INF/proguard/**",
                        "/META-INF/services/**",
                        "/META-INF/gradle/**",
                        "/META-INF/native-image/**",
                        "/META-INF/versions/**",
                        "**/*.version",
                        "**/kotlin/**",
                        "**/*.pro",
                        "**/*.md",
                        "**/*.txt",
                        "**/*.properties",
                        "**/module-info.class",
                        "DebugProbesKt.bin",
                        "org/intellij/**",
                        "org/jetbrains/**",
                        "kotlin/**",
                        "**/kotlin-tooling-metadata.json"
                    )
                }
            }
        }
        debug {
            isMinifyEnabled = false
            isShrinkResources = false
        }
    }
    
    lint {
        baseline = file("lint-baseline.xml")
        abortOnError = false
    }
    
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "/META-INF/DEPENDENCIES"
            excludes += "/META-INF/LICENSE"
            excludes += "/META-INF/LICENSE.txt"
            excludes += "/META-INF/license.txt"
            excludes += "/META-INF/NOTICE"
            excludes += "/META-INF/NOTICE.txt"
            excludes += "/META-INF/notice.txt"
            excludes += "/META-INF/ASL2.0"
            excludes += "/META-INF/*.kotlin_module"
            
            // Enhanced exclusions for app size optimization
            excludes += "/META-INF/MANIFEST.MF"
            excludes += "/META-INF/maven/**"
            excludes += "/META-INF/proguard/**"
            excludes += "/META-INF/services/**"
            excludes += "/META-INF/gradle/**"
            excludes += "/META-INF/native-image/**"
            excludes += "/META-INF/versions/**"
            excludes += "/README.md"
            excludes += "/CHANGELOG.md"
            excludes += "/LICENSE.md"
            excludes += "**/*.md"
            excludes += "**/*.txt"
            excludes += "**/*.properties"
            excludes += "**/module-info.class"
            excludes += "DebugProbesKt.bin"
            excludes += "kotlin/**"
            excludes += "org/intellij/**"
            excludes += "org/jetbrains/**"
        }
    }
    
    bundle {
        storeArchive {
            enable = false
        }
        language {
            enableSplit = true
        }
        density {
            enableSplit = true
        }
        abi {
            enableSplit = true
        }
        texture {
            enableSplit = true
        }
    }
}


dependencies {
    // Platform dependencies first
    implementation(platform(libs.firebase.bom))
    implementation(platform(libs.androidx.compose.bom))

    // Firebase dependencies with enhanced exclusions
    implementation("com.google.firebase:firebase-analytics-ktx") {
        exclude(group = "org.jetbrains.kotlin")
        exclude(group = "org.jetbrains.kotlinx")
    }
    implementation("com.google.firebase:firebase-firestore") {
        exclude(group = "org.jetbrains.kotlin")
        exclude(group = "org.jetbrains.kotlinx")
    }
    implementation("com.google.firebase:firebase-storage") {
        exclude(group = "org.jetbrains.kotlin")
        exclude(group = "org.jetbrains.kotlinx")
    }
    implementation("com.google.firebase:firebase-messaging-ktx") {
        exclude(group = "org.jetbrains.kotlin")
        exclude(group = "org.jetbrains.kotlinx")
    }
    // Firebase Authentication
    implementation("com.google.firebase:firebase-auth-ktx") {
        exclude(group = "org.jetbrains.kotlin")
        exclude(group = "org.jetbrains.kotlinx")
    }
    // Google Sign-In
    implementation(libs.play.services.auth)
    
    // Google Play Billing Library
    implementation(libs.billing.ktx)

    // Palette for color extraction
    implementation(libs.androidx.palette.ktx)

    implementation(libs.androidx.lifecycle.process)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx.v262)
    implementation(libs.androidx.activity.compose)

    // Compose
    implementation(libs.ui)
    implementation(libs.ui.graphics)
    implementation(libs.ui.tooling.preview)
    implementation(libs.androidx.material)
    implementation(libs.firebase.firestore)
    debugImplementation(libs.ui.tooling)

    // Navigation Compose
    implementation(libs.androidx.navigation.compose)

    // Coil for image loading
    implementation(libs.coil.compose)

    // AdMob
    implementation(libs.play.services.ads)

    // Hilt
    implementation(libs.hilt.android)
    ksp(libs.hilt.android.compiler)
    implementation(libs.androidx.hilt.navigation.compose)

    // Coroutines
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.coroutines.play.services)

    // Lifecycle
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)

    // Testing dependencies removed for app size optimization

    // Room
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)

    // DataStore
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.androidx.datastore.preferences.core)

    // Material Icons
    implementation(libs.androidx.material.icons.core)
    implementation(libs.androidx.material.icons.extended)
    
    // Material 3 Expressive with LoadingIndicator
    implementation(libs.material3)

    // Google Fonts
    implementation(libs.androidx.ui.text.google.fonts)

    // Play Core Library for app updates
    implementation(libs.app.update)
    implementation(libs.app.update.ktx)
    
    // WorkManager for background processing
    implementation(libs.androidx.work.runtime.ktx)
    implementation(libs.androidx.hilt.work)
    ksp(libs.androidx.hilt.compiler)
    
    // Gson for JSON serialization/deserialization
    implementation(libs.gson)
    
    // Splash Screen API for amazing startup experience
    implementation(libs.androidx.core.splashscreen)

    // Test dependencies
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}

// Task to build release bundle with symbols for Play Console upload
tasks.register("buildReleaseWithSymbols") {
    description = "Builds release AAB with debug symbols included"
    group = "build"
    
    dependsOn("bundleRelease")
    
    doLast {
        println("✅ Release AAB built with debug symbols included")
        println("📁 AAB location: app/build/outputs/bundle/release/app-release.aab")
        println("🔍 Debug symbols are embedded in the AAB for Play Console crash analysis")
        println("📤 Upload this AAB to Play Console - symbols will be automatically extracted")
    }
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}