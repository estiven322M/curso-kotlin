package com.example.kotlinbasics.DataTypes

import java.math.BigDecimal
import java.math.RoundingMode

fun main(){
    // 1. Inferencia de tipos (por defecto es Double)
    val precio=19.90

    // 2. Declaración explícita de Float mediante el sufijo 'f'
    val peso:Float=75.5f

    // 3. Declaración explícita de Double
    val distancia:Double=1045.54321

    // 4. Casting (conversion) entre tipos numéricos
    // En Kotlin, no hay conversiones implícitas
    // un Float no puede ser asignado a un Double directamente
    val pesoEnDouble:Double=peso.toDouble()
    val distanciaEnFloat:Float=distancia.toFloat()

    println("Precio: $precio (Tipo: ${precio::class.simpleName})")
    println("Peso: $pesoEnDouble")
}


/**  ----------------EJEMPLO DE UNA MALA PRACTICA Y SOLUCION ----------------
 * Se le pide crear una función para calcular el precio final de un producto
 * en un carrito de compras
 */

// Para aplicar funciones financieras, de facturación o e-commerce,
// un centavo de diferencia acumulado en miles de transacciones causa
// descuadres contables masivos
fun calculartotal(precioBase:Double, impuesto:Double):Double{
    return precioBase+(precioBase*impuesto)
}

/**
 * -------------------SOLUCION AL PROBLEMA --------------
 * -------------IMPLEMENTACIÓN RECOMENDADA --------------------
 */
fun calcularTotalProfesional(precioBase: String, impuesto:String): BigDecimal{
    // BigDecimal evita por completo la périda de precición binaria
    val base= BigDecimal(precioBase)
    val tax= BigDecimal(impuesto)

    val total=base.add(base.multiply(tax))
    // Redondeamos a 2 decimales según reglas financieras estándar
    return total.setScale(2, RoundingMode.HALF_EVEN)
}