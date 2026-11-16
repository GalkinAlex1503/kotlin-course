package org.example.org.example.lessons.lesson19.homeworks


//Напишите функцию getMiddleElement<T>(list: List<T>): T?,
// которая будет возвращать средний элемент списка, если он существует.
fun <T> getMiddleElement(list: List<T>): T? {
    return if (list.size % 2 == 0) {
        null
    } else {
        list[(list.size / 2).toInt()]
    }
}

//Напишите класс ListHolder,
// который будет хранить список элементов типа T и иметь метод для добавления и получения всех элементов.
class ListHolder<T>(
    private val listElem: MutableList<T>
) {
    fun addElem(elem: T) {
        listElem.add(elem)
    }

    fun getList(): List<T> {
        return listElem.toList()
    }
}

//Создай интерфейс Mapper с двумя дженериками, который будет определять методы для преобразования:
//элементов одного типа в элементы другого типа
//списка элементов одного типа в список элементов другого типа
interface Mapper<T, R> {
    fun transform(elem: T): R
    fun convertList(list: List<T>): List<R>

}

//Создай класс PhrasesToListOfStrings и имплементируй интефрейс Mapper с типами String и List<String>.
// Метод преобразования должен разбивать входящую строку по символу пробела и возвращать список из полученных слов.
// Метод преобразования списков с аналогичной механикой.
class PhrasesToListOfStrings : Mapper<String, List<String>> {
    override fun transform(elem: String): List<String> {
        return elem.split(" ")
    }

    override fun convertList(list: List<String>): List<List<String>> {
        return list.map { transform(it) }
    }
}

//Напиши интерфейс Validator с дженериком с функцией валидации, которая будет принимать элемент с типом дженерика и возвращать булево значение.
interface Validator<T> {
    fun check(elem: T): Boolean
}

//Создай класс StringValidator и имплементируй интерфейс Validator с типом String?.
// Реализуй проверку, что строка не является null, не пустая и не состоит из одних пробелов.
class StringValidator : Validator<String?> {
    override fun check(elem: String?): Boolean {
        return !elem.isNullOrBlank()
    }
}

//Создай класс OddValidator и имплементируй интерфейс Validator типизированный по Int. Реализуй проверку, что число чётное.
class OddValidator : Validator<Int> {
    override fun check(elem: Int): Boolean {
        return elem % 2 == 0
    }
}

//Создай класс ListValidator с дженериком, ограниченным типом Number, имплементируй интерфейс Validator типизированный по типу List с nullable типом дженерика класса
//Реализуй проверку:
//Ни один элемент списка не является null
//Ни один элемент приведённый к типу Double не равен 0.0
class ListValidator : Validator<List<Number?>> {
    override fun check(elem: List<Number?>): Boolean {
        if (elem.isEmpty()) {
            return false
        }

        elem.forEach {
            //      println(it)
            it ?: return false
        }
        elem.forEach {
            if (it?.toDouble() == 0.0) {
                return false
            }
        }
        return true
    }
}


fun main() {


    println()
    println(getMiddleElement(listOf("sdfs", "sdfs")))
    println(getMiddleElement(listOf("sdfs", "gfgfh", "fghfgh")))
    println(getMiddleElement(listOf(1, 2, 3, 4, 5)))
    println()

    println()
    val exm3 = ListHolder(mutableListOf(1, 2, 3, 4))
    exm3.addElem(9)
    println(exm3.getList())
    println()

    println()
    val exm5 = PhrasesToListOfStrings()
    println(exm5.transform("sdfsf sdfsd sdfs"))
    println()
    println(exm5.convertList(listOf("sdfd cxv", "bvnbn oipo")))
    println()

    println()
    val exm7 = StringValidator()
    println(" string (${"  "}) ${exm7.check("  ")}")
    println(" string (${"sdfsd"}) ${exm7.check("sdfsd")}")
    println()

    println()
    val exm9 = OddValidator()
    var num = 5
    println(" ${num} - ${exm9.check(num)}")
    num = 6
    println(" ${num} - ${exm9.check(num)}")
    println()

    println()
    val exm10 = ListValidator()
    println(" ()   ${exm10.check(listOf())} ")
    println(" (1, null , 2)   ${exm10.check(listOf(1, null, 2))} ")
    println(" (1,  2, 0 , 4)   ${exm10.check(listOf(1, 2, 0, 4))} ")
    println(" (1,  2, 3 , 4)   ${exm10.check(listOf(1, 2, 3, 4))} ")
}