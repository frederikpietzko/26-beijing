plugins {
    kotlin("jvm") version "2.5.0-RC2"
}

repositories { mavenCentral() }

sourceSets.create("broken") {
    compileClasspath += sourceSets.main.get().output + sourceSets.main.get().compileClasspath
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll(
            "-Xcollection-literals",
            "-Xexplicit-context-arguments",
            "-Xcompanion-blocks-and-extensions",
            "-Xfull-value-classes",
            "-Xstrict-equality-for-structural-classes",
            "-Xcontext-sensitive-resolution",
        )
    }
}

tasks.register<JavaExec>("runExample") {
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set(providers.gradleProperty("main"))
}
