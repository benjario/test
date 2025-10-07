package app

fun main() {
    println("ingresar numero:")
    val num1: Int = readLine()?.toInt()!!

    println("ingresar otro numero:")
    val num2: Int = readLine()?.toInt()!!


    if (num1 == num2) {
        println("Son iguales")
    } else {
        println("No son iguales")
    }
}