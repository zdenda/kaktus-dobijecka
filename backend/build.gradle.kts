// App Engine Backend build file

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.appengine)
}

// Private IDs and keys (git-ignored); see appengine-settings.gradle.kts.sample
apply(from = "appengine-settings.gradle.kts")

val googleCloudProjectId = extra["googleCloudProjectId"] as String
val adminEmail = extra["adminEmail"] as String
val fcmServerKey = extra["fcmServerKey"] as String

// The sources are UTF-8 (CheckServlet has Czech literals); don't depend on the platform default
tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

// give test dependencies access to compileOnly dependencies to emulate providedCompile
configurations {
    testImplementation {
        extendsFrom(compileOnly.get())
    }
}

dependencies {

    compileOnly(libs.servlet.api)
    compileOnly(libs.appengine.resources)

    implementation(libs.appengine.api)
    implementation(libs.firebase.admin)
    implementation(libs.objectify) //TODO v6.0
    implementation(libs.jsoup)
    implementation(libs.json.simple)
    implementation(libs.javax.activation) // necessary for sending emails

    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)

}

tasks.war {
    filesMatching("WEB-INF/appengine-web.xml") {
        expand("fcmKey" to fcmServerKey, "email" to adminEmail)
    }
}

/*
Make sure you are authenticated with the correct account,
if there's a Permissions error during AppEngine deploy.
Run command: gcloud auth list
and then: gcloud config set account `ACCOUNT`
*/
appengine {
    // To use pinned Cloud SDK version: tools { cloudSdkVersion = "x.y.z" }
    run {
        host = "0.0.0.0"
        automaticRestart = true
        //TODO: this doesn't work, so the jvmFlag has to be used instead
        //datastorePath = "$rootDir/backend/local_db.bin"
        jvmFlags = listOf(
            "-Ddatastore.backing_store=$rootDir/backend/local_db.bin",
            "-Dappengine.fullscan.seconds=5",
            //"-Xdebug", "-Xrunjdwp:transport=dt_socket,server=y,suspend=y,address=5005",
        )
    }
    deploy {
        projectId = googleCloudProjectId
        version = "54"
        // keep the old version running, do the switch manually in administration
        stopPreviousVersion = false
        promote = false
    }
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

kotlin {
    jvmToolchain(17)
}

tasks.test {
    useJUnitPlatform()
}
