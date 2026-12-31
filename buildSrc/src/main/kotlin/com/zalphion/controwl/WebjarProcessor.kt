package com.zalphion.controwl

import org.gradle.api.artifacts.Configuration
import org.gradle.api.tasks.Sync

fun Sync.extractWebJar(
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
                path = "$targetSubDir/${match.groupValues[1]}"
            } else {
                exclude()
            }
        }
        includeEmptyDirs = false
    }
}