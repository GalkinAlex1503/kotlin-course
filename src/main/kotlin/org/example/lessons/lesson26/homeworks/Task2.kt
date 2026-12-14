package org.example.org.example.lessons.lesson26.homeworks

import java.io.File

fun main() {
    val file = File(ConstHomeWork.WORKSPACE + "task2/testDir")
    file.mkdirs()
    if (file.isDirectory) {
        println(file.absoluteFile)
    }
}