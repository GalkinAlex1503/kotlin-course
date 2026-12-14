package org.example.org.example.lessons.lesson26.homeworks

import java.io.File

fun main() {
    val file = File(ConstHomeWork.WORKSPACE + "/task5/config/config.txt")
    file.parentFile.mkdirs()
    file.createNewFile()

    val paramMap = mapOf(
        "key1" to "vol1",
        "key2" to "vol2",
        "key3" to "vol3"
    )
    file.writeText(paramMap.map { it.key + "=" + it.value }.joinToString("\n"))

    val txtList = file.readLines()
    val mapRead = txtList.associate {
        val str = it.split("=")
        str[0] to str[1]
    }
    mapRead.forEach { println(it.value) }
}