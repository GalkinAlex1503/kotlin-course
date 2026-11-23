package org.example.org.example.lessons.lesson21.homeworks

fun analyzeDataType(param: Any) {
    when (param) {
        is String -> println("Это строка: [$param]")
        is Int -> println("Это целое число: [$param]")
        is List<*> -> println("Это список, количество элементов: [${param.size}]")
        is Map<*, *> -> println("Это список, количество элементов: [${param.size}]")
        else -> println("Неизвестный тип данных")
    }
}



fun safeCastToList(param: Any): Int {
    return (param as? List<*>)?.size ?: -1
}



fun getStringLengthOrZero(param: Any?): Int {
    return (param as? String)?.length ?: 0
}



fun calcSquare(num: Any): Double {
    return when (num) {
        is String -> num.toDouble() * num.toDouble()
        is Int -> num.toDouble() * num.toDouble()
        is Double -> num * num
        else -> {
            0.0
        }
    }
}



fun sumIntOrDoubleValues(listElem: List<Any>): Double {
    var result = 0.0
    return listElem.map { (it as? Number ?: 0.0).toDouble() }.sum()
}


fun tryCastToListAndPrint(param: Any) {
    (param as? List<*>)?.forEach {
        val elem = it as? String
        println(elem ?: "$it not a String")
    } ?: println("not a List")
}

fun main() {
    println("Task 1")
    analyzeDataType("sdfsd")
    analyzeDataType(13)
    analyzeDataType(listOf("sdfs", "fghfg"))
    analyzeDataType(mapOf("k1" to "v1", "k2" to "v2"))
    analyzeDataType(0.0)
    println()

    println("Task 2")
    println("list ->  ${safeCastToList(listOf("sdfs", "sdfdf"))}")
    println("Int ->  ${safeCastToList(13)}")
    println()

    println("Task 3")
    println("String -> ${getStringLengthOrZero("sdfsdf")}")
    println("null -> ${getStringLengthOrZero(null)}")
    println("Int -> ${getStringLengthOrZero(13)}")
    println()

    println("Task 4")
    println("2.5 -> ${calcSquare(2.5)}")
    println("\"2.5\" -> ${calcSquare("2.5")}")
    println()

    println("Task 5")
    val listOne = listOf("asda", 1, 2.0)
    println("$listOne -> ${sumIntOrDoubleValues(listOne)}")
    println()

    println("Task 6")
    val listTask6 = listOf("sdfs", "fghfg", 13)
    println(listTask6)
    tryCastToListAndPrint(listTask6)

}