package app

fun main() {
    println("indique la temperatura:")
    val temp: Double = readLine()?.toDouble()!!

    println("esta soleado? indique true o false.")
    val sunny: Boolean = readLine()?.toBoolean()!!

    println("esta caluroso? indique true o false.")
    val hot: Boolean = readLine()?.toBoolean()!!

    println("soleado? $sunny. cual es la temperatura?: $temp. esta caluroso? $hot")
}
