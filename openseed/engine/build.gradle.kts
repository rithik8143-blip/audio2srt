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
    implementation(project(":core"))
    testImplementation(libs.junit)
    testImplementation(libs.coroutines.core)
    testImplementation(libs.serialization.json)
    nativeLinux(libs.libtorrent4j.linux)
}

// Extract the Linux x86_64 native library so JVM tests can run a real libtorrent session.
// The jar can contain several builds (x86_64, arm64...); keep their paths and pick x86_64 at test time.
val extractNative by tasks.registering(Copy::class) {
    from(nativeLinux.map { zipTree(it) }) { include("**/*.so") }
    into(layout.buildDirectory.dir("native"))
    includeEmptyDirs = false
}

tasks.test {
    dependsOn(extractNative)
    // One libtorrent session per JVM, like the app (several start/stop cycles in one JVM can crash natively).
    forkEvery = 1
    val nativeDir = layout.buildDirectory.dir("native")
    doFirst {
        val libs = nativeDir.get().asFile.walkTopDown().filter { it.isFile && it.name.endsWith(".so") }.toList()
        println("libtorrent4j native libs: " + libs.joinToString { it.relativeTo(nativeDir.get().asFile).path })
        val lib = libs.sortedByDescending { f -> val p = f.path.lowercase(); ("x86_64" in p || "amd64" in p || "x86-64" in p).compareTo(false) }.first()
        systemProperty("libtorrent4j.jni.path", lib.absolutePath)
    }
    environment("LIVE_TESTS", System.getenv("LIVE_TESTS") ?: "0")
    testLogging {
        events("passed", "failed", "skipped", "standardOut", "standardError")
        showStandardStreams = true
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }
}
