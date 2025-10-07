package app

fun main() {
    println("tienes trabajo?")
    val job: Boolean = readLine()?.toBoolean()!!

    println("eres mayor de edad?")
    val mayor: Boolean = readLine()?.toBoolean()!!

    if (job == mayor) {
        println("Son iguales")
    } else {
        println("No son iguales")
    }
}