package com.zalphion.controwl

import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.tasks.Exec
import org.gradle.jvm.toolchain.JavaToolchainService
import java.io.File

fun Exec.startDevelopmentServer(port: Int) {
    val javaToolchains = project.extensions.getByType(JavaToolchainService::class.java)
    val java = project.extensions.getByType(JavaPluginExtension::class.java)

    val binDir = javaToolchains
        .launcherFor(java.toolchain).get()
        .metadata.installationPath.dir("bin").asFile

    val isWindows = System.getProperty("os.name").lowercase().contains("win")
    val jwebserver = File(binDir, "jwebserver${if (isWindows) ".exe" else ""}")

    commandLine(jwebserver.absolutePath, "-p", port)
}