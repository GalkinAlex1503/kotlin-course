package org.example.org.example.lessons.lesson27.homeworks.task4

import org.example.org.example.lessons.lesson27.homeworks.task1.Planets

fun superFilter(subFun: (Planets) -> Boolean): Planets {
    return Planets.entries.firstOrNull(subFun) ?: throw Exception("список пустой")
}

fun main() {
    val positiveFileter: (Planets) -> Boolean = {
        it.distance <= 1.0 && it.ordinal > 1
    }
    println(superFilter(positiveFileter))
    val negativeFilter: (Planets) -> Boolean = {
        it.name.startsWith("M")
    }
    println(superFilter(negativeFilter))
}