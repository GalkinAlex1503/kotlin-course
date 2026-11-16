package org.example.org.example.lessons.lesson20.homeworks.extensions

fun Number.within(other: Double, deviation: Double): Boolean {
    return (this.toDouble() - other) <= deviation
}