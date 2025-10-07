package app

fun main() {
    println("aprobaste?:")
    val aprobe: Boolean = readLine()?.toBoolean()!!

    println("por favor, ingres su nota:")
    val note: Int = readLine()?.toInt()!!

    println("nota: $note. aprobado?: $aprobe")
}
