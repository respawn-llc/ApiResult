import com.android.build.api.variant.HostTestBuilder

plugins {
    id("com.android.application")
    detektConvention
    alias(libs.plugins.compose.compiler)
}

kotlin {
    compilerOptions {
        jvmTarget.set(Config.jvmTarget)
        freeCompilerArgs.addAll(Config.jvmCompilerArgs)
        optIn.addAll(Config.optIns)
        progressiveMode = true
    }
}

android {
    namespace = "${Config.namespace}.sample"
    compileSdk(Config.compileSdk)

    defaultConfig {
        applicationId = Config.artifactId
        minSdk = Config.appMinSdk
        targetSdk = Config.targetSdk
        versionCode = 1
        versionName = Config.versionName
        testInstrumentationRunner = Config.testRunner
        proguardFiles(getDefaultProguardFile(Config.defaultProguardFile), Config.proguardFile)
    }
    compileOptions {
        sourceCompatibility = Config.javaVersion
        targetCompatibility = Config.javaVersion
    }
    lint {
        warning += "AutoboxingStateCreation"
    }
    buildFeatures {
        buildConfig = true
        compose = true
    }
}

androidComponents {
    beforeVariants(selector().withBuildType("release")) {
        // Compose Preview packages resources from the host test component.
        it.hostTests.getValue(HostTestBuilder.UNIT_TEST_TYPE).enable = true
    }
}

dependencies {
    implementation(projects.core)
    implementation(libs.androidx.core)
    implementation(libs.compose.ui)
    implementation(libs.compose.foundation)
    implementation(libs.compose.activity)
    implementation(libs.compose.preview)
    implementation(libs.compose.lifecycle.runtime)
    implementation(libs.compose.lifecycle.viewmodel)
    implementation(libs.compose.material3)
    debugImplementation(libs.compose.tooling)
}
