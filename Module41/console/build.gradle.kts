
plugins {
    id("java-library")
    kotlin("jvm")
    id("org.jetbrains.kotlin.plugin.serialization")
}

group = "com.example.console"
version = "1.0-SNAPSHOT"


dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0")
}

java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11
    }
}

tasks.register<JavaExec>("runConsole") {
    group = "application"
    description = "Запускает консольное приложение"
    mainClass.set("com.example.console.Main2Kt")
    classpath = sourceSets["main"].runtimeClasspath
    standardInput = System.`in`
}