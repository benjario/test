package app

fun main(){
    var contador: Int =1
    var suma: Int = 0

    while (contador <= 100){
        suma = suma + contador
        contador++
    }
    println("el resultado de la suma de los primero 100 numeros es: $suma")
    println("fin del programa")
}