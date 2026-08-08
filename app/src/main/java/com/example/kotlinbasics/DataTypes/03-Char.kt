package com.example.kotlinbasics.DataTypes

/**
 * En Kotlin, el tipo Char representa un carácter Unicode de 16 bits. La regla sintáctica es:
 * "Los caracterese siempre se definen entre comillas simples ('A')
 * mientras que las cadenas de texto utilizan comillas dobles ("A")
 */

// Secuencias de escape
/**
 * Existen caracteres que no pueden escribirse directamente en el teclado o que tienen
 * un significado especial para el compilador. Para representarlos, utilizamos la barra
 * invertida \ (backslah)
 *
 * \n: salto de línea
 * \t tabulación
 * \' comilla simple
 * \": comilla doble
 * \\: barra invertida literal
 * \\uXXXX: caracter unicode donde XXXX es el código hexadecimal
 */

fun main(){
    // 1. Declaración explícita e inferencia
    val inicial:Char='J'
    val numeroComoCaracter='5'

    // 2. Uso de secuencias de escape
    val comillaSimple='\''
    val corazon = '\u2764' // Representación Unicode de un corazon

    // 3. Funciones de extensión utilitarias de Kotlin
    println(" ¿Es un digito?: ${numeroComoCaracter.isDigit()}")// true
    println(" ¿Es una letra?: ${inicial.isLetter()}")  // true
    println(" ¿Es minuscula': ${inicial.isLowerCase()}") // false
    println(corazon)

    // 4. Conversión a su código numérico subyacente
    val codigoNumerico=inicial.code
    println("El codigo Unicode/ASCII de 'J' es: ${codigoNumerico}")
}