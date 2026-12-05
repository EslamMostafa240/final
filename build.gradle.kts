buildscript {
    val compose_ui_version by extra("1.7.5")
    val compose_bom_version by extra("2024.12.01")
    val kotlin_version by extra("2.1.0")
    val agp_version by extra("8.13.2")
    val room_version by extra("2.6.1")
    val workmanager_version by extra("2.9.0")
    val hilt_version by extra("2.51.1")
    val coroutines_version by extra("1.8.0")
    val lifecycle_version by extra("2.8.4")
    val nav_version by extra("2.8.4")
    val material_version by extra("1.3.1")
    val constraintlayout_version by extra("2.2.0")
    val espresso_version by extra("3.6.1")
    val junit_version by extra("4.13.2")
    val truth_version by extra("1.4.2")
    val compose_version by extra("1.6.4")
    val accompanist_version by extra("0.32.0")
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    dependencies {
        classpath("com.android.tools.build:gradle:$agp_version")
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:$kotlin_version")
        classpath("org.jetbrains.kotlin:compose-compiler-gradle-plugin:$kotlin_version")
        classpath("com.google.dagger:hilt-android-gradle-plugin:$hilt_version")
    }
}

tasks.register("clean", Delete::class) {
    delete(rootProject.layout.buildDirectory)
}