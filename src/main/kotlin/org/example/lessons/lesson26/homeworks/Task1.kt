package org.example.org.example.lessons.lesson26.homeworks

import java.io.File

fun main() {
    val file = File(ConstHomeWork.WORKSPACE + "task1/example.txt")
    file.parentFile.mkdirs()
    val isNewFileCreated: Boolean = file.createNewFile()
    if (isNewFileCreated) {
        println("Файл был создан")
    } else {
        println("Файл уже существует")
    }
    println("writeText")
    file.writeText("Hello, Kotlin!")

    if (file.exists()) {
        println("Файл существует")
    } else {
        println("Файл не найден")
    }
}