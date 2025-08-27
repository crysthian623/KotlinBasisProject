package edu.unicatolica.kotlin

fun main() {
    var nota1: Double
    var nota2: Double
    var nota3: Double

    do {
        println("Ingrese la primera nota: ")
        nota1 = readLine()!!.toDouble()
    } while (nota1 < 0 || nota1 > 5)

    do {
        println("Ingrese la segunda nota: ")
        nota2 = readLine()!!.toDouble()
    } while (nota2 < 0 || nota2 > 5)

    do {
        println("Ingrese la tercera nota: ")
        nota3 = readLine()!!.toDouble()
    } while (nota3 < 0 || nota3 > 5)

    val promedio = (nota1 + nota2 + nota3) / 3
    println("El promedio de las 3 notas es: $promedio")
}
