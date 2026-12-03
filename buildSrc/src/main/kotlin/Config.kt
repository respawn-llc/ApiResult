@file:Suppress(
    "MemberVisibilityCanBePrivate",
    "MissingPackageDeclaration",
    "UndocumentedPublicClass",
    "UndocumentedPublicProperty"
)

import com.android.build.api.dsl.CompileSdkSpec
import org.gradle.api.JavaVersion
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

object Config {

    const val group = "pro.respawn"
    const val artifact = "apiresult"

    const val artifactId = "$group.$artifact"

    const val majorRelease = 2
    const val minorRelease = 2
    const val patch = 1
    const val postfix = "" // include dash
    const val versionName = "$majorRelease.$minorRelease.$patch$postfix"
    const val url = "https://github.com/respawn-llc/ApiResult"
    const val licenseName = "The Apache Software License, Version 2.0"
    const val licenseUrl = "http://www.apache.org/licenses/LICENSE-2.0.txt"
    const val scmUrl = "https://github.com/respawn-llc/ApiResult.git"
    const val name = "ApiResult"

    @Suppress("MaxLineLength")
    const val description = """ApiResult is a Kotlin Multiplatform declarative error handling library. Just like Arrow's Either, but without the complexity."""
    const val supportEmail = "hello@respawn.pro"
    const val vendorName = "Respawn Open Source Team"
    const val vendorId = "respawn-app"
    const val developerUrl = "https://respawn.pro"

    // kotlin

    val jvmTarget = JvmTarget.JVM_11
    val javaVersion = JavaVersion.VERSION_11
    val compileSdk: CompileSdkSpec.() -> Unit = {
        version = release(37) { minorApiLevel = 2 }
    }
    const val targetSdk = 36
    const val minSdk = 23
    const val appMinSdk = 26

    val optIns = listOf(
        "kotlinx.coroutines.ExperimentalCoroutinesApi",
        "kotlinx.coroutines.FlowPreview",
        "kotlin.RequiresOptIn",
        "kotlin.experimental.ExperimentalTypeInference",
        "kotlin.uuid.ExperimentalUuidApi",
        "kotlin.contracts.ExperimentalContracts",
    )
    val compilerArgs = listOf(
        "-Xdont-warn-on-error-suppression",
        "-Xexpect-actual-classes",
        "-Xconsistent-data-class-copy-visibility",
        "-Xwarning-level=NOTHING_TO_INLINE:disabled",
        "-Xwarning-level=UNUSED_ANONYMOUS_PARAMETER:disabled",
        "-Xcallable-references-to-contextual",
        "-Xcollection-literals",
        "-Xcompanion-blocks",
        "-Xcontext-sensitive-resolution",
        "-Xeager-lambda-analysis",
        "-Xexplicit-context-arguments",
        "-Xreturn-value-checker=check",
        "-Xstrict-equality-for-structural-classes",
    )
    val jvmCompilerArgs = buildList {
        add("-jvm-default=enable")
        add("-Xstring-concat=inline")
        add("-Xlambdas=indy")
        add("-Xjdk-release=${jvmTarget.target}")
    }
    val wasmCompilerArgs = listOf("-Xwasm-use-new-exception-proposal", "-Xwasm-debugger-custom-formatters")

    // android
    const val namespace = artifactId
    const val testRunner = "androidx.test.runner.AndroidJUnitRunner"
    const val defaultProguardFile = "proguard-android-optimize.txt"
    const val proguardFile = "proguard-rules.pro"

    val stabilityLevels = listOf("preview", "eap", "alpha", "beta", "m", "cr", "rc")
    val minStabilityLevel = stabilityLevels.indexOf("beta")

    object Detekt {

        const val configFile = "detekt.yml"
        val includedFiles = listOf("**/*.kt", "**/*.kts")
        val excludedFiles = listOf("**/resources/**", "**/build/**", "**/.idea/**")
    }
}
