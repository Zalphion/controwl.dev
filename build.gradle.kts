import com.sass_lang.embedded_protocol.OutputStyle
import com.zalphion.controwl.loadSvg
import com.zalphion.controwl.saveSvg
import com.zalphion.controwl.stripMetadata
import io.freefair.gradle.plugins.sass.SassCompile
import java.io.File

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.catalog.update)
    alias(libs.plugins.sass.base)
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(libs.kotlinx.html)
    implementation(libs.commonmark)
    implementation(libs.http4k.format.moshi)
    implementation(libs.http4k.format.jackson.xml)

    runtimeOnly(libs.webjars.alpinejs)
    runtimeOnly(libs.webjars.bootstrap)
    runtimeOnly(libs.webjars.boostrap.icons)
}

val siteDir = layout.buildDirectory.dir("site")

val html = tasks.register<JavaExec>("html") {
    group = "site"
    description = "Generate index.html in site dir"

    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set("com.zalphion.controwl.MainKt")

    argumentProviders.add(CommandLineArgumentProvider {
        listOf(
            siteDir.get().asFile.absolutePath,
            "https://www.controwl.dev"
        )
    })

    inputs.files(sourceSets.main.get().allSource)
    outputs.dir(siteDir)
}

data class WebjarRule(
    val artifactName: String,
    val targetSubDir: String = artifactName,
    val sourceSubDir: String = "",
    val includePattern: String = "**/*"
)

val scss = tasks.register<SassCompile>("scss") {
    group = "site"
    description = "Compiles SCSS to CSS"

    source = fileTree("src/main/scss")

    destinationDir = layout.buildDirectory.dir("css")

    outputStyle = OutputStyle.COMPRESSED
}

val generateControwlIcons = tasks.register<DefaultTask>("generateControwlIcons") {
    group = "site"
    description = "Strip editor metadata and generate the Controwl icon variants"

    val sourceDir = layout.projectDirectory.dir("src/main/svg")
    val outputDir = layout.buildDirectory.dir("generated/icons")

    inputs.dir(sourceDir)
    outputs.dir(outputDir)

    doLast {
        for (file in sourceDir.asFileTree) {
            val svg = file.loadSvg()
            svg.documentElement.stripMetadata()
            svg.saveSvg(outputDir.get().file(file.name).asFile)
        }
    }
}

val webjarRules = listOf(
    WebjarRule(artifactName = "alpinejs", sourceSubDir = "dist"),
    WebjarRule(artifactName = "bootstrap", sourceSubDir = "dist"),
    WebjarRule(artifactName = "bootstrap-icons")
)

val static = tasks.register<Sync>("static") {
    group = "site"
    description = "Copy assets to site dir"
    dependsOn(scss)

    from(scss) {
        into("css")
    }
    from("src/main/img") {
        into("img")
    }
    from(generateControwlIcons) {
        into("img")
    }
    from("src/main/js") {
        into("js")
    }

    // webjars
    for (rule in webjarRules) {
        from(configurations.runtimeClasspath.map { cp ->
            cp.filter { it.name.startsWith(rule.artifactName) && it.name.endsWith(".jar") }.map { zipTree(it) }
        }) {
            val subPathPrefix = if (rule.sourceSubDir.isNotEmpty()) "${rule.sourceSubDir}/" else ""
            val fullInclude = "META-INF/resources/webjars/${rule.artifactName}/*/$subPathPrefix${rule.includePattern}"
            val regex = Regex("^META-INF/resources/webjars/${Regex.escape(rule.artifactName)}/[^/]+/$subPathPrefix(.*)$")

            include(fullInclude)
            eachFile {
                val match = regex.matchEntire(path)
                if (match != null) {
                    path = "${rule.targetSubDir}/${match.groupValues[1]}"
                } else {
                    exclude()
                }
            }
            includeEmptyDirs = false
        }
    }

    into(siteDir.map { it.dir("static") })
}

tasks.build {
    dependsOn(html, static)
}

val serve = tasks.register<Exec>("serve") {
    group = "site"
    description = "Starts a local web server using the JDK's built-in jwebserver"
    dependsOn(tasks.build)

    workingDir = siteDir.get().asFile
    val port = 8080

    doFirst {
        val binDir = javaToolchains.launcherFor(java.toolchain).get()
            .metadata.installationPath.dir("bin").asFile

        val isWindows = System.getProperty("os.name").lowercase().contains("win")
        val jwebserver = File(binDir, "jwebserver${if (isWindows) ".exe" else ""}")

        commandLine(jwebserver.absolutePath, "-p", port)
    }
}

kotlin {
    jvmToolchain(27)
    compilerOptions {
        allWarningsAsErrors = true
    }
}