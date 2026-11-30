package org.example.org.example.lessons.lesson23.homeworks

fun String.example03(arg: Int, symbol: Char): Boolean {
    return length < arg && contains(symbol)
}
fun main() {
    val e3 = fun String.(arg: Int, symbol: Char): Boolean {
        return length < arg && contains(symbol)
    }
    val e33: String.(Int, Char) -> Boolean = { arg, symbol ->
        length < arg && contains(symbol)
    }
}