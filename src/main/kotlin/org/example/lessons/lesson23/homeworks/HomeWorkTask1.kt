package org.example.org.example.lessons.lesson23.homeworks


fun main() {


    val funTask1AnonymousFun = fun() {
        println(ConstHomeWork.TXT)
    }


    val funTask1LambdaType: () -> Unit = {
        println(ConstHomeWork.TXT)
    }


    val funTask1LambdaShort = {
        println(ConstHomeWork.TXT)
    }

    //tests
    println("Задание 1")
    funTask1AnonymousFun()
    funTask1LambdaType()
    funTask1LambdaShort()

}


fun funTask1() {
    println(ConstHomeWork.TXT)
}