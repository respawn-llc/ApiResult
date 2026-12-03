plugins {
    id("pro.respawn.shared-library")
    detektConvention
    alias(libs.plugins.maven.publish)
    dokkaDocumentation
}

dependencies {
    commonMainApi(libs.kotlin.coroutines.core)

    jvmTestImplementation(libs.bundles.unittest)
    jvmTestImplementation(libs.kotest.junit)
}
