package org.example.org.example.lessons.lesson28.homeworks

import com.google.gson.GsonBuilder
import java.io.File


fun main() {
    //Serialize
    val gson = GsonBuilder().setPrettyPrinting().create()
    val json = gson.toJson(sto)
    val fileName =
        "C:\\work\\stimmax\\kotlin-course\\src\\main\\kotlin\\org\\example\\lessons\\lesson28\\sto.txt"
    val fileDestination = File(fileName)
    fileDestination.createNewFile()
    fileDestination.writeText(json)

    //Deserialize
    val fileSource = File(fileName)
    val jsonNew = fileSource.readText()
    val stoNew: Employee = gson.fromJson(jsonNew, Employee::class.java)
    println(stoNew)

}