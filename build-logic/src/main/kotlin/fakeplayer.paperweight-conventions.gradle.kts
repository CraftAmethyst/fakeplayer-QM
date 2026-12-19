import org.gradle.api.JavaVersion
import org.gradle.api.attributes.java.TargetJvmVersion
import org.gradle.jvm.toolchain.JavaLanguageVersion
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.tasks.compile.JavaCompile
import io.github.hello09x.buildlogic.BuildConstants

plugins {
    id("fakeplayer.java-conventions")
    id("io.papermc.paperweight.userdev")
}

val bundleVersion = when (project.name) {
    "fakeplayer-v26_2" -> "26.2.build.111-stable"
    "fakeplayer-v26_3" -> "26.3.build.49-alpha"
    "fakeplayer-v26_4" -> "26.4.1.build.74-alpha"
    else -> error("Unsupported Paperweight module: ${project.name}")
}

dependencies {
    paperweight.paperDevBundle(bundleVersion)
}

extensions.configure<JavaPluginExtension> {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}
tasks.withType<JavaCompile>().configureEach { options.release.set(21) }
listOf("compileClasspath", "runtimeClasspath", "testCompileClasspath", "testRuntimeClasspath").forEach { name ->
    configurations.named(name) {
        attributes.attribute(TargetJvmVersion.TARGET_JVM_VERSION_ATTRIBUTE, 25)
    }
}

dependencies {
    add("compileOnly", project(":fakeplayer-core"))
    add("compileOnly", project(":fakeplayer-api"))
    add("compileOnly", "org.projectlombok:lombok:${BuildConstants.lombok}")
    add("annotationProcessor", "org.projectlombok:lombok:${BuildConstants.lombok}")
}
