import com.sass_lang.embedded_protocol.OutputStyle
import com.zalphion.controwl.extractWebJar
import com.zalphion.controwl.loadSvg
import com.zalphion.controwl.saveSvg
import com.zalphion.controwl.startDevelopmentServer
import com.zalphion.controwl.stripMetadata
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
    implementation(libs.http4k.format.jackson.xml)

    runtimeOnly(libs.webjars.font.rubik)
    runtimeOnly(libs.webjars.font.montseratt)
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
        startDevelopmentServer(port)
    }
}

kotlin {
    jvmToolchain(27)
    compilerOptions {
        allWarningsAsErrors = true
    }
}