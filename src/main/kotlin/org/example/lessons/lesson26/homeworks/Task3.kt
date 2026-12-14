package org.example.org.example.lessons.lesson26.homeworks

import java.io.File

fun main() {
    val structure = File(ConstHomeWork.WORKSPACE + "task3/structure")
    structure.mkdirs()
    println(structure.path)
    val subDir1 = File(structure.path + "/subDir1")
    val subDir2 = File(structure.path + "/subDir2")
    subDir1.mkdir()
    subDir2.mkdir()
    println(subDir1.path + " " + subDir2.path)
}