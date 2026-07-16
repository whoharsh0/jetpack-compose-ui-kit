plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    `maven-publish`
}

val composeCraftVersion: String = project.findProperty("COMPOSECRAFT_VERSION")?.toString() ?: "3.0.0"
val composeCraftGroup: String = project.findProperty("COMPOSECRAFT_GROUP")?.toString() ?: "com.composecraft"

android {
    namespace = "com.composecraft.ui.theme"
    compileSdk = 35
    defaultConfig {
        minSdk = 26
        consumerProguardFiles("consumer-rules.pro")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    buildFeatures { compose = true }
    publishing { singleVariant("release") { withSourcesJar() } }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.material3)
    debugImplementation(libs.androidx.ui.tooling)
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = composeCraftGroup
                artifactId = "composecraft-theme"
                version = composeCraftVersion
                pom {
                    name.set("ComposeCraft Theme")
                    description.set("100 theme presets and design tokens for ComposeCraft")
                }
            }
        }
    }
}
