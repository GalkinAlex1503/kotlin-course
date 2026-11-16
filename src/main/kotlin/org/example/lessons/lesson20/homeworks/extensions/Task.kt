package org.example.org.example.lessons.lesson20.homeworks.extensions

//
//1.Определите функцию-расширение для массива чисел, которая не принимает аргументов и возвращает пару из чисел - первое и последнее. Если массив был пуст то вернуть пару из null значений.
//2.Создайте функцию-расширение для изменяемого списка элементов:
//  1.с дженериком T ограниченным интерфейсом Comparable<T>
//  2.которая принимает булево значение
//  3.возвращает этот же список только в виде неизменяемого
//  4.сам изменяемый список при этом должен стать отсортированным по возрастанию, если в функцию передано true и по убыванию, если false (используем функции sort() и sortDescending()
//3.Создайте функцию-расширение для nullable словаря с дженериком:
//  1.Ключ является дженериком
//  2.Значение является списком из дженериков
//  3.Принимает целое число
//  4.Возвращает nullable словарь из ключей изначального словаря приведённых к строке через toString()
//  5.Значений из nullable дженерика, взятых из изначального ключа-списка по индексу из аргумента, если такого индекса нет - значением будет null

fun Array<Int>.funA(): Pair<Int, Int> {
    return 0 to 0
}

fun Char?.funB(arg1: Int, arg2: Int, arg3: Boolean) {
    println("funB arg1: $arg1  arg2: $arg2 arg3: $arg3")
}

fun <T> MutableList<T>.funC(arg1: T?, arg2: Int): T? {
    if (arg2 >= this.size) return null
    return if (this.get(arg2) === arg1) arg1
    else null

}

fun <T> Map<T, List<T>>?.funD(arg1: Int): Map<String, T?> {
    val vol: T? = null
    return mapOf("sdfs" to vol)
}

fun Long?.funE(): String {
    return this?.toString() ?: ""
}