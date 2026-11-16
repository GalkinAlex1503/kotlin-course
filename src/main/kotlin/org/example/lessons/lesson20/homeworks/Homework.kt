package org.example.org.example.lessons.lesson20.homeworks

import org.example.org.example.lessons.lesson20.homeworks.extensions.funA
import org.example.org.example.lessons.lesson20.homeworks.extensions.funB
import org.example.org.example.lessons.lesson20.homeworks.extensions.funC
import org.example.org.example.lessons.lesson20.homeworks.extensions.funD
import org.example.org.example.lessons.lesson20.homeworks.extensions.funE
import org.example.org.example.lessons.lesson20.homeworks.extensions.within

fun main(revert: Pair<String, String>.() -> Unit) {
    val exmplA = arrayOf(1, 2, 3, 4, 5)
    println("funA ${exmplA.funA()}")
    println()

    val exmplB = 'c'
    exmplB.funB(1, 2, true)
    println()

    val exmplC = mutableListOf("one", "two")
    println("funC ${exmplC.funC("two", 1)} ")
    println("funC ${exmplC.funC("two", 0)} ")
    println()

    val exmplD = mapOf("one" to listOf("o", "n", "e"), "two" to listOf("t", "w", "o"))
    println("funD ${exmplD.funD(2)}")
    println()

    val exmplE = 1000L
    println("funD ${exmplE.funE()}")
    println()


    println("Проверка допустимого отклонения числа")
    val explWithin = 100.0
    val other = 101.0
    val deviation = 2.0
    println("$explWithin  -> ${explWithin.within(other, deviation)} ")
    println()
}