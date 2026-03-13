package com.example.console

import kotlinx.coroutines.*
import java.io.File
import java.security.MessageDigest
import kotlin.system.measureTimeMillis

fun main() = runBlocking {
    println("Searching for duplicate json files")

    val folder = "C:\\test\\json_files"
    val timeout = 5L

    println("Folder: $folder")
    println("Timeout: $timeout sec")

    val time = measureTimeMillis {
        val result = withTimeoutOrNull(timeout * 1000) { // автоматически отменяет карутины
            val files = File(folder).walk() // идем по директориям и поддиректориям
                .filter { it.isFile && it.extension == "json" }
                .toList()

            println("Found files: ${files.size}")

            val hashes = files.map { file -> // распараллеливаем поиск
                async {
                    val hash = calculateHash(file)
                    file to hash
                }
            }.awaitAll()

            val groups = hashes.groupBy { it.second }.filter { it.value.size > 1 }

            if (groups.isEmpty()) {
                println("No duplicates found")
            } else {
                println("Found duplicates: ${groups.size} groups")
                groups.forEach { (hash, list) ->
                    println("\nFiles with same content:")
                    list.forEach { println("  ${it.first.name}") }
                }
            }
        }

        if (result == null) {
            println("Interrupted by timeout $timeout")
        }
    }

    println("Time: ${time / 1000.0} sec")
}

suspend fun calculateHash(file: File): String = withContext(Dispatchers.IO) {
    val digest = MessageDigest.getInstance("SHA-256")
    file.inputStream().use { stream ->
        val buffer = ByteArray(8000)
        var read: Int
        while (stream.read(buffer).also { read = it } != -1) {
            digest.update(buffer, 0, read)
        }
    }
    digest.digest().joinToString("") { "%02x".format(it) }
}