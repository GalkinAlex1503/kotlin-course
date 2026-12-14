package org.example.org.example.lessons.lesson27.homeworks.task2

import org.example.org.example.lessons.lesson27.homeworks.task1.TypeRealEstate

fun printSort() {
    TypeRealEstate.entries.sortedBy { it.name.length }.map { println(it.description) }
}

fun main() {
    printSort()
}
