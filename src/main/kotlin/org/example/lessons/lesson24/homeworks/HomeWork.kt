package org.example.org.example.lessons.lesson24.homeworks


fun funEx1(arg: Boolean, func: (String) -> Unit): Int {
    return 10
}

fun Int.funEx2(func: Int.(String) -> List<String>): List<String> {
    return func("sdfsdfs")
}

fun <T, R> T.funEx3(func: T.() -> R): R {
    return func()
}

fun funEx4(arg: String): () -> String {
    val func: () -> String = { arg }
    return func
}

fun <U> U.funEx5(): (String) -> U {
    val func: (String) -> U = { this }
    return func
}
