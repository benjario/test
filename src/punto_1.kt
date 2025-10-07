@file:JvmName("UnoKt")

package app

fun main() {
    println("por favor, ingres su usuario:")
    val user = readLine()

    println("ingrese su contraseña")
    val password = readLine()

    println("hola $user, contraseña $password")
}