package com.example.kotlinbasics.DataTypes

// ------------------ STRING ---------------------------------
/**
 * Un String en Kotlin representa una cadena (secuencia) de caracteres.
 * Sin embargo, no es un simple tipo de dato primitivo; es un objeto complejo con un
 * comportamiento muy específico: la inmutabilidad.
 * En el desarrollo de Android, se utiliza String constantemente en las siguientes capas arquitectónicas
 *
 * ---- CAPA DE PRESENTACIÓN ( Jetpack Compose): para mostrar texto mediante el Composable Text()
 *      o capturar entrada de usuario mediante TextField()
 * -----CAPA DE DATOS (Network/APIS): los JSON que descargamos de internet (mediante Retrofit)
 *      son enormes cadenas de texto antes de serializadas en Data Classes
 */

// --------------------- CONCEPTOS --------------------------------------
/**
 * Inmutabilidad:
 * En Kotlin, al igual que en Java un objeto String es inmutable. Esto significa que una vez que un String
 * se crea en memoria RAM, su contenido no puede ser modificado.
 *
 * String Templates:
 * Kotlin introduce la interpolación, utilizando el símbolo $ dentro de la cadena, lo cual hace el código
 * inmensamente más limpio, legible y seguro.
 *
 * Raw Strings:
 * Kotlin permite crear Raw Strings delimitándolos con triple comilla doble (""")
 */

fun main (){
    // 1. Declaración estándar
    val lenguaje="Kotlin"
    val version =2.0

    // 2. Conctatenación antigua
    val textoMalo=lenguaje+" esta es la versión "+version
    println(textoMalo)

    // 3. String Templates / Interpolacion
    // se usa el símbolo de dolar
    val textoBueno = "$lenguaje esta en la version $version"
    println(textoBueno)

    // 4. Interpolación con expresiones
    // si se necesita evaluar una lógica dentro del String, se usa ${}
    val textoEvaluado = "El doble de la versión es ${version*2}"
    println(textoEvaluado)

    // 5. Raw String (Triple Comillar)
    // ideal para inyectar un Prompt complejo a Gemini AI o escribir un JSON
    val promptGemini="""
        Actúa como un experto en $lenguaje .
        Por favor, analiza el siguiente código.
        "No" omitir detalles.
    """.trimIndent() // trimIndent elimina los espacios en blanco del margen izquierdo

    println(promptGemini)
}