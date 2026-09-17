plugins {
    alias(libs.plugins.kotlin.multiplatform).apply(false)
    alias(libs.plugins.androidMultiplatformLibrary).apply(false)
    alias(libs.plugins.compose).apply(false)
    alias(libs.plugins.compose.compiler).apply(false)
    id("maven-publish")
}

fun RepositoryHandler.githubPackages() {
    maven("https://maven.pkg.github.com/wiqis/compose-icons") {
        name = "GitHubPackages"
        credentials {
            username = (System.getenv("GPR_USER")).toString()
            password = (System.getenv("GPR_API_KEY")).toString()
        }
    }
}

allprojects {
    plugins.apply("maven-publish")

    publishing {
        repositories {
            githubPackages()
        }
    }

    repositories {
        google()
        mavenCentral()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    }
}
