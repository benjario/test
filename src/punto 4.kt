package app

fun main() {
    println("ingresar numero:")
    val num1: Int = readLine()?.toInt()!!

    val mitad: Double = num1.toDouble() / 2

    println(mitad)
}