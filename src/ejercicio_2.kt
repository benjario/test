package app

fun main() {
    println("eres mayor de edad?:")
  val mayor: String = readLine()?.toString()!!

    println("por favor, ingres su edad:")
    val age: Int = readLine()?.toInt()!!

    println("edad: $age. eres mayor de edad?: $mayor")
}
