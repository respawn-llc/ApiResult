import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.targets.js.dsl.KotlinJsBinaryMode

plugins {
    kotlin("multiplatform")
    id("com.android.kotlin.multiplatform.library")
}

extensions.configure<KotlinMultiplatformExtension> {
    explicitApi()
    withSourcesJar()
    compilerOptions {
        extraWarnings = true
        progressiveMode = true
        optIn.addAll(Config.optIns)
        freeCompilerArgs.addAll(Config.compilerArgs)
    }
    jvm {
        compilerOptions {
            jvmTarget = Config.jvmTarget
            freeCompilerArgs.addAll(Config.jvmCompilerArgs)
        }
    }
    targets.withType<KotlinMultiplatformAndroidLibraryTarget>().configureEach {
        namespace = Config.namespace
        compileSdk(Config.compileSdk)
        minSdk = Config.minSdk
        // The library has no Android platform references or resources. Building with a newer SDK
        // must not make that SDK a requirement for consumers of the AAR.
        aarMetadata { minCompileSdk = 1 }
        compilerOptions {
            jvmTarget = Config.jvmTarget
            freeCompilerArgs.addAll(Config.jvmCompilerArgs)
        }
    }
    js {
        browser()
        nodejs()
        binaries.library()
        binaries.configureEach {
            if (mode == KotlinJsBinaryMode.PRODUCTION) {
                linkTask.configure { compilerOptions.freeCompilerArgs.add("-Xenable-advanced-optimizations") }
            }
        }
    }
    wasmJs {
        outputModuleName = project.name
        browser()
        nodejs()
        binaries.library()
        compilerOptions.freeCompilerArgs.addAll(Config.wasmCompilerArgs)
    }
    @OptIn(org.jetbrains.kotlin.gradle.ExperimentalWasmDsl::class)
    wasmWasi { wasmtime() }
    linuxX64()
    linuxArm64()
    mingwX64()
    iosArm64()
    iosSimulatorArm64()
    iosX64()
    macosArm64()
    tvosArm64()
    tvosSimulatorArm64()
    watchosArm64()
    watchosDeviceArm64()
    watchosSimulatorArm64()
}
