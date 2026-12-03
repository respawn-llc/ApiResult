import dev.detekt.gradle.Detekt

plugins {
    id("dev.detekt")
}

detekt {
    config.setFrom(rootProject.layout.projectDirectory.file("detekt.yml"))
    buildUponDefaultConfig = true
}

dependencies {
    detektPlugins(project.the<VersionCatalogsExtension>().named("libs").findBundle("detekt").get())
}

val analysis = tasks.withType<Detekt>()
analysis.configureEach {
    val buildOutput = layout.buildDirectory.get().asFile
    include("**/*.kt", "**/*.kts")
    exclude { it.file.startsWith(buildOutput) }
}

// The presence of sources changes the task graph, so it must be a configuration-cache input.
abstract class HasDetektSources : ValueSource<Boolean, HasDetektSources.Parameters> {
    interface Parameters : ValueSourceParameters {
        val sources: ConfigurableFileCollection
    }

    override fun obtain() = !parameters.sources.isEmpty
}

tasks.register("detektAll") {
    group = "verification"
    description = "Check nonempty Kotlin source sets without compiling the module."
    dependsOn(providers.provider {
        // Detekt exposes source-set analysis by task name, not by a distinct task type.
        val candidates = if (pluginManager.hasPlugin("org.jetbrains.kotlin.multiplatform")) {
            analysis.named { it.endsWith("SourceSet") }.names
        } else {
            setOf("detekt")
        }
        candidates.map { analysis.named(it).get() }.filter { task ->
            providers.of(HasDetektSources::class) { parameters.sources.from(task.source) }.get()
        }
    })
}
