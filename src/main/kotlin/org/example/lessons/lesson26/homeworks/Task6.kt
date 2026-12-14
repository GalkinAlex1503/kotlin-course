package org.example.org.example.lessons.lesson26.homeworks

import java.io.File

fun main() {
    val workspace = File(ConstHomeWork.WORKSPACE)

    val files: Array<File>? = workspace.listFiles()
    println("directories")
    files?.forEach { checkFiles(it, false) }
    println("files")
    files?.forEach { checkFiles(it, true) }

}

fun checkFiles(files: File, showFile: Boolean) {
    val files: Array<File>? = files.listFiles()
    files?.forEach {
        if (it.isFile) {
            if (showFile) {
                println(it)
            }
        } else {
            if (!showFile) {
                println(it)
            }
            checkFiles(it, showFile)
        }
    }
}