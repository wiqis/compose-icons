plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.compose)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.androidMultiplatformLibrary)
    id("maven-publish")
}

group = "com.wiqis.compose-icons"
version = "1.1.1"

kotlin {
    android {
        namespace = "compose.icons.materialdesignicons"
        compileSdk = 37
        minSdk = 21
    }
    jvm("desktop") {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }
    js {
        browser()
    }
    sourceSets {
        getByName("commonMain") {
            dependencies {
                api(compose.runtime)
                api(compose.foundation)
                api(compose.ui)
            }
        }
    }
}
