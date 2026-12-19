package org.example

import kotlin.math.sqrt

fun main() {
    println("Лабораторная работа 0. Основы Kotlin")

    task1()
    task2()
    task3()
    task4()
    task5()
    task6()
    task7()
    task8()
    task9()
    task10()
}

fun task1() {
    println("Задание 1. Сумма первой и последней цифры")
    print("Введите целое положительное число: ")
    val number = readln().toInt()

    var first = number
    while (first >= 10) {
        first /= 10
    }
    val last = number % 10
    println("Через деление: $first + $last = ${first + last}")

    val text = number.toString()
    val firstChar = text.first().digitToInt()
    val lastChar = text.last().digitToInt()
    println("Через строку: $firstChar + $lastChar = ${firstChar + lastChar}")
}

fun task2() {
    println("Задание 2. Статистика введённых чисел (0 — конец ввода)")
    var count = 0
    var sum = 0.0
    while (true) {
        print("Число: ")
        val value = readln().toDouble()
        if (value == 0.0) {
            break
        }
        count++
        sum += value
    }
    println("Количество: $count")
    println("Сумма: $sum")
    if (count == 0) {
        println("Среднее арифметическое: 0.0")
    } else {
        println("Среднее арифметическое: ${sum / count}")
    }
}

fun task3() {
    println("Задание 3. Угадай число")
    val a = (0..10).random()
    while (true) {
        print("Ваш вариант: ")
        val b = readln().toInt()
        when {
            b > a -> println("Много")
            b < a -> println("Мало")
            else -> {
                println("Угадал")
                break
            }
        }
    }
}

fun task4() {
    println("Задание 4. Первые n простых чисел")
    print("n = ")
    val n = readln().toInt()
    var found = 0
    var number = 2
    while (found < n) {
        if (isPrime(number)) {
            found++
            println("$found${ordinalEnding(found)} число: $number")
        }
        number++
    }
}

fun isPrime(number: Int): Boolean {
    var divisor = 2
    while (divisor * divisor <= number) {
        if (number % divisor == 0) {
            return false
        }
        divisor++
    }
    return number >= 2
}

fun ordinalEnding(number: Int): String {
    return when (number % 10) {
        1, 2 -> "-ое"
        3 -> "-е"
        else -> "-ое"
    }
}

fun task5() {
    println("Задание 5. Элементы больше своих соседей")
    val numbers = arrayOf(3, 8, 2, 10, 4, 4, 15, 6, 1)

    print("for: ")
    for (index in 1 until numbers.size - 1) {
        if (numbers[index] > numbers[index - 1] && numbers[index] > numbers[index + 1]) {
            print("${numbers[index]} ")
        }
    }
    println()

    print("while: ")
    var index = 1
    while (index < numbers.size - 1) {
        if (numbers[index] > numbers[index - 1] && numbers[index] > numbers[index + 1]) {
            print("${numbers[index]} ")
        }
        index++
    }
    println()

    print("forEach: ")
    numbers.forEachIndexed { position, value ->
        if (position > 0 && position < numbers.size - 1) {
            if (value > numbers[position - 1] && value > numbers[position + 1]) {
                print("$value ")
            }
        }
    }
    println()
}

fun task6() {
    println("Задание 6. Произведение, минимум и максимум массива")
    val numbers = arrayOf(4, 7, 2, 9, 5)

    var product = 1
    var min = numbers[0]
    var max = numbers[0]
    for (number in numbers) {
        product *= number
        if (number < min) {
            min = number
        }
        if (number > max) {
            max = number
        }
    }
    println("for: произведение = $product, min = $min, max = $max")

    product = 1
    min = numbers[0]
    max = numbers[0]
    var index = 0
    while (index < numbers.size) {
        product *= numbers[index]
        if (numbers[index] < min) {
            min = numbers[index]
        }
        if (numbers[index] > max) {
            max = numbers[index]
        }
        index++
    }
    println("while: произведение = $product, min = $min, max = $max")

    product = 1
    min = numbers[0]
    max = numbers[0]
    numbers.forEach { number ->
        product *= number
        if (number < min) {
            min = number
        }
        if (number > max) {
            max = number
        }
    }
    println("forEach: произведение = $product, min = $min, max = $max")

    println("reduce: произведение = ${numbers.reduce { acc, number -> acc * number }}")
    println("min/max: min = ${numbers.minOrNull()}, max = ${numbers.maxOrNull()}")
}

fun sqr(n: Double): Double {
    return n * n
}

fun discriminant(a: Double, b: Double, c: Double): Double {
    return sqr(b) - 4 * a * c
}

fun rootsNumber(a: Double, b: Double, c: Double): Int {
    val d = discriminant(a, b, c)
    return when {
        d > 0 -> 2
        d == 0.0 -> 1
        else -> 0
    }
}

fun quadraticRoot(a: Double, b: Double, c: Double) {
    when (rootsNumber(a, b, c)) {
        2 -> {
            val d = discriminant(a, b, c)
            val x1 = (-b + sqrt(d)) / (2 * a)
            val x2 = (-b - sqrt(d)) / (2 * a)
            println("Два корня: x1 = $x1, x2 = $x2")
        }

        1 -> println("Один корень: x = ${-b / (2 * a)}")
        else -> println("Вещественных корней нет")
    }
}

fun task7() {
    println("Задание 7. Квадратное уравнение")
    print("Введите a, b и c через пробел: ")
    val (a, b, c) = readln().split(" ").map { it.toDouble() }
    println("Количество корней: ${rootsNumber(a, b, c)}")
    quadraticRoot(a, b, c)
}

class ArrayStats(private val numbers: IntArray) {
    fun sumPositive(): Int {
        var sum = 0
        for (number in numbers) {
            if (number > 0) {
                sum += number
            }
        }
        return sum
    }

    fun product(): Long {
        var product = 1L
        for (number in numbers) {
            product *= number
        }
        return product
    }

    fun average(): Double {
        var sum = 0
        for (number in numbers) {
            sum += number
        }
        return sum.toDouble() / numbers.size
    }
}

fun task8() {
    println("Задание 8. Класс с массивом чисел")
    val stats = ArrayStats(intArrayOf(5, -3, 8, 4, -7, 2))
    println("Сумма положительных: ${stats.sumPositive()}")
    println("Произведение: ${stats.product()}")
    println("Среднее арифметическое: ${stats.average()}")
}

class Vector(val x: Double, val y: Double, val z: Double) {
    fun length(): Double {
        return sqrt(sqr(x) + sqr(y) + sqr(z))
    }

    fun scalarProduct(other: Vector): Double {
        return x * other.x + y * other.y + z * other.z
    }

    infix fun dot(other: Vector): Double {
        return scalarProduct(other)
    }

    operator fun times(other: Vector): Double {
        return scalarProduct(other)
    }

    override fun toString(): String {
        return "($x, $y, $z)"
    }
}

fun scalarProduct(first: Vector, second: Vector): Double {
    return first.x * second.x + first.y * second.y + first.z * second.z
}

fun task9() {
    println("Задание 9. Класс Vector")
    val first = Vector(1.0, 2.0, 3.0)
    val second = Vector(3.0, 2.0, 1.0)
    println("Длина вектора $first: ${first.length()}")
    println("Метод: ${first.scalarProduct(second)}")
    println("Инфиксная запись: ${first dot second}")
    println("Оператор *: ${first * second}")
    println("Функция вне класса: ${scalarProduct(first, second)}")
}

open class Vehicle(open val name: String = "Автомобиль", open val speed: Int = 50) {
    open fun start() {
        println("$name начал движение со скоростью $speed км/ч")
    }

    open fun stop() {
        println("$name остановился")
    }
}

class Boat : Vehicle() {
    override val name = "Лодка"
    override val speed = 30

    override fun start() {
        println("$name отплыла от причала со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name бросила якорь")
    }
}

class Plane : Vehicle() {
    override val name = "Самолёт"
    override val speed = 900

    override fun start() {
        println("$name взлетел со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name совершил посадку")
    }
}

class Tank : Vehicle() {
    override val name = "Танк"
    override val speed = 60

    override fun start() {
        println("$name завёлся и поехал со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name остановился")
    }
}

fun task10() {
    println("Задание 10. Наследование от Vehicle")
    val vehicles = listOf(Boat(), Plane(), Tank())
    for (vehicle in vehicles) {
        vehicle.start()
        vehicle.stop()
    }
}
