plugins {
    `kotlin-dsl`
}

// Gradle runs on JDK 27; compile its plugins to a target its embedded Kotlin compiler supports.
java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}
kotlin.compilerOptions.jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17

dependencies {
    implementation(libs.detekt.gradle)
    implementation(libs.android.gradle)
    implementation(libs.kotlin.gradle)
    implementation(libs.dokka.gradle)
}
