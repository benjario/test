package app

fun main() {
    println("ingresar numero:")
    val num1: Int = readLine()?.toInt()!!

    println("ingresar otro numero:")
    val num2: Int = readLine()?.toInt()!!


    val sumaTotal: Int = num1 + num2

    println(sumaTotal)
    }
