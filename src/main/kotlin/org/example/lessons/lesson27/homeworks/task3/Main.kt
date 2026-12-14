package org.example.org.example.lessons.lesson27.homeworks.task3

import org.example.org.example.lessons.lesson27.homeworks.task1.StatusTests

fun testStart(subfun: () -> Unit): StatusTests {
    try {
        subfun()
        return StatusTests.PASS
    } catch (e: AssertionError) {
        return StatusTests.FAIlURE
    } catch (e: Exception) {
        return StatusTests.BROKEN
    }
}

fun main() {

}