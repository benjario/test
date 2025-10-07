package app

fun main() {
    println("ingresar el precio del objeto a comprar:")
    val num1: Int = readLine()?.toInt()!!

    val mitad: Double = num1.toDouble() + (num1 * 0.21)

    println(mitad)
}