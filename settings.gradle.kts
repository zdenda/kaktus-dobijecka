pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }

    // Resolve the App Engine plugin ID to its Maven artifact.
    // The plugin ID "com.google.cloud.tools.appengine-appenginewebxml" is a
    // sub-plugin registered by the "appengine-gradle-plugin" artifact;
    // no plugin marker artifact is published for it.
    resolutionStrategy {
        eachPlugin {
            if (requested.id.id.startsWith("com.google.cloud.tools.appengine")) {
                useModule("com.google.cloud.tools:appengine-gradle-plugin:${requested.version}")
            }
        }
    }
}

// dependencyResolutionManagement and RepositoriesMode are still @Incubating
@Suppress("UnstableApiUsage")
dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "KaktusDobijecka"

include(":app", ":backend")
