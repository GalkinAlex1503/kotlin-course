package org.example.org.example.lessons.lesson26.homeworks

import java.io.File

fun main() {
    val file = File(ConstHomeWork.WORKSPACE + "/task4/temp")
    file.mkdirs()
    println("create files system")
    for (i in 1..5) {
        val tempDir = File(file.path).resolve(i.toString())
        tempDir.mkdirs()
        for (j in 1..3) {
            val tempFile = File(tempDir.path).resolve("$j.txt")
            tempFile.createNewFile()
        }
    }

    println("delete files system ${file.path}")
    file.parentFile.deleteRecursively()
}