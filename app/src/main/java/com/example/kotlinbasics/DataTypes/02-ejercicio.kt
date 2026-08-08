package com.example.kotlinbasics.DataTypes

/**
 * Caso de uso real en la capa ViewModel de una aplicación Android: validar que una contraseña introducida
 * en un TextField de Jetpack Compose sea segura.
 */

// MALA PRACTICAS
/**
 * Por que tiene malas prácticas el siguiente código:
 * Evaluar códigos ASCII manualmente (caracter>='A') ignora letras con tildes y alfabetos internacionales.
 * Romperá la app si un usuario en otro idioma intenta registrarse
 */
fun main(){

    fun esContrasenaSegura(password:String):Boolean{
        var tieneNumero=false
        var tieneMayuscula=false

        for(i in 0 until password.length){
            val caracter=password[i]
            if(caracter >='0' && caracter<='9'){
                tieneNumero=true
            }
            if(caracter>='A' && caracter<='Z'){
                tieneMayuscula=true
            }
        }
        return tieneNumero && tieneMayuscula && password.length >=8
    }


    // ---------------IMPLEMENTACIÓN CON BUENAS PRÁCTICAS -----------------
    class AuthViewModel{
        fun isPasswordValid(password:String):Boolean{
            if(password.length<8){
                return false
            }

            // Kotlin trata a un string como un Iterable<Char>
            // Usamos la función 'any' que evalúa cada Char internamente
            val hasDigit=password.any{it.isDigit()}
            val hasUpperCase = password.any{it.isUpperCase()}

            // isUpperCase() soporta caracteres internacionales
            return hasDigit && hasUpperCase
        }
    }




}