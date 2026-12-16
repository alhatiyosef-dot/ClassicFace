plugins { id("com.android.application") }
android {
    namespace = "com.example.classicface"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.example.classicface"
        minSdk = 33
        targetSdk = 34
        versionCode = 3
        versionName = "3.0"
    }
    flavorDimensions += "face"
    productFlavors {
        create("infograph") { dimension = "face"; applicationIdSuffix = ".infograph" }
        create("modular") { dimension = "face"; applicationIdSuffix = ".modular" }
        create("firewater") { dimension = "face"; applicationIdSuffix = ".firewater" }
        create("liquidmetal") { dimension = "face"; applicationIdSuffix = ".liquidmetal" }
    }
}
