pluginManagement {
    val flutterSdkPath =
        run {
            val properties = java.util.Properties()
            file("local.properties").inputStream().use { properties.load(it) }
            val flutterSdkPath = properties.getProperty("flutter.sdk")
            require(flutterSdkPath != null) { "flutter.sdk not set in local.properties" }
            flutterSdkPath
        }

    includeBuild("$flutterSdkPath/packages/flutter_tools/gradle")

    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("dev.flutter.flutter-plugin-loader") version "1.0.0"
    id("com.android.application") version "9.1.0" apply false
    // START: FlutterFire Configuration
    id("com.google.gms.google-services") version("4.4.4") apply false
    // END: FlutterFire Configuration
    id("org.jetbrains.kotlin.android") version "2.4.0" apply false
    id 'com.google.gms.google-services' version '4.4.2' apply false
    id "com.google.gms.google-services"

}
dependencies {
    // Import the Firebase BoM
 implementation platform('com.google.firebase:firebase-bom:33.6.0')
 // TODO: Add the dependencies for Firebase products you want to use
 // When using the BoM, don't specify versions in Firebase dependencies
 implementation 'com.google.firebase:firebase-analytics'
 // Add the dependencies for any other desired Firebase products
 // https://firebase.google.com/docs/android/setup#available-libraries
}
include(":app")
