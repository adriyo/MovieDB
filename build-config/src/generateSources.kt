package com.adriyo

import org.jetbrains.amper.plugins.*
import java.nio.file.Path
import java.util.*
import kotlin.io.path.*

@TaskAction
@OptIn(ExperimentalPathApi::class)
fun generateSources(
    @Input propertiesFile: Path,
    @Output generatedSourceDir: Path,
) {
    generatedSourceDir.deleteRecursively()

    val outputFile = generatedSourceDir / "AppEnvironment.kt"

    if (!propertiesFile.isRegularFile()) {
        error("The file $propertiesFile does not exist")
    }
    println("Generating sources")

    val properties = propertiesFile.bufferedReader().use { reader ->
        Properties().apply { load(reader) }
    }.toMap()

    outputFile.createParentDirectories()

    val code = buildString {
        appendLine("package core.network")
        appendLine()
        appendLine("object AppEnvironment {")
        for ((key, value) in properties) {
            appendLine("    const val `$key`: String = \"$value\"")
        }
        appendLine("}")
    }
    outputFile.writeText(code)
}