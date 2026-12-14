package org.example.org.example.lessons.lesson26.homeworks

import java.io.File

fun main() {
    val file = File(ConstHomeWork.WORKSPACE + "/task7/docs")
    file.mkdirs()

    val fileReadMe = File(file.path + "/readme.md")
    if (fileReadMe.exists()) {
        println("the file exists")
    } else {
        fileReadMe.createNewFile()
        fileReadMe.writeText("This is a README file.")
    }
}