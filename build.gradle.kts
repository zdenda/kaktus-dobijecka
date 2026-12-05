// Top-level build file where you can add configuration options common to all sub-projects/modules.

plugins {
    alias(libs.plugins.android.application) apply false
    // Not applied in :app (AGP's built-in Kotlin compiles it), but declared here so that a single
    // Kotlin Gradle plugin version is on the build classpath for both :app and :backend.
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.google.services) apply false
    alias(libs.plugins.firebase.crashlytics) apply false
    alias(libs.plugins.appengine) apply false
}

/*
// Show warnings for deprecation during after build
subprojects {
    tasks.withType<JavaCompile>().configureEach {
        options.compilerArgs.add("-Xlint:deprecation")
    }
}
*/

tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}
