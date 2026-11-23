package org.example.org.example.lessons.lesson22.homeworks

fun main() {
    val arr = listOf(1, 2, 3)
    try {
        arr[4]
    } catch (e: ArrayIndexOutOfBoundsException) {
        throw MyArrayIndexOutOfBoundsException(e)
    }
}