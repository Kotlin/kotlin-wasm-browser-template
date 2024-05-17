rootProject.name = "kotlin-wasm-browser-template"

pluginManagement {
    val kotlinRepoUrl: String? = providers.gradleProperty("kotlin_repo_url").orNull

    repositories {
        gradlePluginPortal()

        kotlinRepoUrl?.also { maven(it) }
    }
}

dependencyResolutionManagement {
    val kotlinVersion: String? = providers.gradleProperty("kotlin_version").orNull

    versionCatalogs {
        create("libs") {
            kotlinVersion?.let {
                version("kotlin", it)
            }
        }
    }
}
