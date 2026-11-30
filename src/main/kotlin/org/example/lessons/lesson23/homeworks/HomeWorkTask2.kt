package org.example.org.example.lessons.lesson23.homeworks

fun example02(arg: String): Int {
    return arg.length
}
fun main() {
    val e2 = fun (arg: String): Int {
        return arg.length
    }
    val e22: (String) -> Int = {
        it.length
    }
    val e222 = { arg: String ->
        arg.length
    }
}