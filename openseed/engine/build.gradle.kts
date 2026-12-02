plugins {
    alias(libs.plugins.kotlin.jvm)
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}
kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) } }

val nativeLinux: Configuration by configurations.creating

dependencies {
    api(libs.libtorrent4j)
    testImplementation(project(":core"))
    testImplementation(libs.junit)
    testImplementation(libs.coroutines.core)
    testImplementation(libs.serialization.json)
    nativeLinux(libs.libtorrent4j.linux)
}

// Extract the Linux x86_64 native library so JVM tests can run a real libtorrent session.
val extractNative by tasks.registering(Copy::class) {
    from(nativeLinux.map { zipTree(it) }) { include("**/*.so") }
    into(layout.buildDirectory.dir("native"))
    eachFile { relativePath = RelativePath(true, name) }
    includeEmptyDirs = false
}

tasks.test {
    dependsOn(extractNative)
    val lib = layout.buildDirectory.file("native/libtorrent4j.so")
    doFirst { systemProperty("libtorrent4j.jni.path", lib.get().asFile.absolutePath) }
    environment("LIVE_TESTS", System.getenv("LIVE_TESTS") ?: "0")
    testLogging {
        events("passed", "failed", "skipped", "standardOut", "standardError")
        showStandardStreams = true
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }
}
