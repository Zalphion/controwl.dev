import com.sass_lang.embedded_protocol.OutputStyle
import io.freefair.gradle.plugins.sass.SassCompile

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
    implementation(libs.svgo)
    implementation(libs.twelvemonkeys)

    runtimeOnly(libs.batik)
    runtimeOnly(libs.twelvemonkeys.batik)
    runtimeOnly(libs.twelvemonkeys.bmp)
    runtimeOnly(libs.twelvemonkeys.webp)
}

val siteDir = layout.buildDirectory.dir("site")
val generatedDir = layout.buildDirectory.dir("generated/kotlin")

val generate = tasks.register<JavaExec>("generate") {
    group = "site"
    description = "Generate index.html in site dir"

    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set("com.zalphion.controwl.MainKt")

    argumentProviders.add(CommandLineArgumentProvider {
        listOf(
            generatedDir.get().asFile.absolutePath,
            "https://www.controwl.dev"
        )
    })

    inputs.files(sourceSets.main.get().allSource)
    outputs.dir(generatedDir)
}

val scss = tasks.register<SassCompile>("scss") {
    group = "site"
    description = "Compiles SCSS to CSS"

    source = fileTree("src/main/scss")

    destinationDir = layout.buildDirectory.dir("css")

    outputStyle = OutputStyle.COMPRESSED
}

val site = tasks.register<Sync>("site") {
    group = "site"
    description = "Copy assets to site dir"
    dependsOn(scss, generate)

    from(generate)
    from(scss) {
        into("static/css")
    }
    from("src/main/img") {
        into("static/img")
    }
    from("src/main/js") {
        into("static/js")
    }

    val webjars = configurations.detachedConfiguration(
        dependencies.create(libs.webjars.alpinejs.get()),
        dependencies.create(libs.webjars.bootstrap.get()),
        dependencies.create(libs.webjars.boostrap.icons.get()),
        dependencies.create(libs.webjars.font.montseratt.get()),
        dependencies.create(libs.webjars.font.rubik.get()),
        dependencies.create(libs.webjars.font.roboto.get())
    )

    extractWebJar(webjars, "alpinejs", sourceSubDir = "dist")
    extractWebJar(webjars, "bootstrap", sourceSubDir = "dist")
    extractWebJar(webjars, "bootstrap-icons")
    extractWebJar(webjars, libs.webjars.font.montseratt.get().name, targetSubDir = "fonts/montseratt", includePatterns = arrayOf("index.css", "files/*-normal.woff2"))
    extractWebJar(webjars, libs.webjars.font.rubik.get().name, targetSubDir = "fonts/rubik", includePatterns = arrayOf("index.css", "files/*-normal.woff2"))
    extractWebJar(webjars, libs.webjars.font.roboto.get().name, targetSubDir = "fonts/roboto", includePatterns = arrayOf("index.css", "files/*-normal.woff2"))

    into(siteDir)
}

tasks.build {
    dependsOn(site)
}

val serve = tasks.register<Exec>("serve") {
    group = "site"
    description = "Starts a local web server using the JDK's built-in jwebserver"
    dependsOn(tasks.build)

    workingDir = siteDir.get().asFile
    val port = 8080

    doFirst {
        val binDir = javaToolchains
            .launcherFor(java.toolchain).get()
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

private fun Sync.extractWebJar(
    config: Configuration,
    artifactName: String,
    targetSubDir: String = artifactName,
    sourceSubDir: String = "",
    vararg includePatterns: String = arrayOf("**/*")
) {
    val subPathPrefix = if (sourceSubDir.isNotEmpty()) "${sourceSubDir}/" else ""
    val regex = "^META-INF/resources/webjars/${Regex.escape(artifactName)}/[^/]+/$subPathPrefix(.*)$".toRegex()

    from(config.elements.map { locations ->
        locations.filter { it.asFile.name.startsWith(artifactName) && it.asFile.name.endsWith(".jar") }.map { project.zipTree(it.asFile) }
    }) {
        for (pattern in includePatterns) {
            include("META-INF/resources/webjars/${artifactName}/*/$subPathPrefix$pattern")
        }
        eachFile {
            val match = regex.matchEntire(path)
            if (match != null) {
                path = "static/$targetSubDir/${match.groupValues[1]}"
            } else {
                exclude()
            }
        }
        includeEmptyDirs = false
    }
}