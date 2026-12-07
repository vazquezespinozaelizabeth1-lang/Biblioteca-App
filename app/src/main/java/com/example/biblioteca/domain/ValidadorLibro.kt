package com.example.biblioteca.domain

import java.util.Calendar

data class ErroresLibro(
    val titulo: String? = null,
    val autor: String? = null,
    val isbn: String? = null,
    val genero: String? = null,
    val anio: String? = null,
    val ejemplares: String? = null
) {
    val hayErrores: Boolean
        get() = listOf(titulo, autor, isbn, genero, anio, ejemplares).any { it != null }
}

object ValidadorLibro {
    fun validar(
        titulo: String,
        autor: String,
        isbn: String,
        genero: String,
        anio: String,
        ejemplares: String
    ): ErroresLibro {
        val anioActual = Calendar.getInstance().get(Calendar.YEAR)
        val isbnLimpio = isbn.replace("-", "").replace(" ", "")
        val anioNum = anio.trim().toIntOrNull()
        val ejemplaresNum = ejemplares.trim().toIntOrNull()

        return ErroresLibro(
            titulo = if (titulo.isBlank()) "El título es obligatorio" else null,
            autor = if (autor.isBlank()) "El autor es obligatorio" else null,
            isbn = if (isbnLimpio.isNotEmpty() &&
                !(isbnLimpio.all { it.isDigit() } && isbnLimpio.length in listOf(10, 13))
            ) "El ISBN debe tener 10 o 13 dígitos" else null,
            genero = if (genero.isBlank()) "El género es obligatorio" else null,
            anio = when {
                anio.isBlank() -> "El año es obligatorio"
                anioNum == null -> "Escribe solo números"
                anioNum < 1000 || anioNum > anioActual -> "Año válido: 1000 a $anioActual"
                else -> null
            },
            ejemplares = when {
                ejemplares.isBlank() -> "Los ejemplares son obligatorios"
                ejemplaresNum == null -> "Escribe solo números"
                ejemplaresNum < 0 -> "No puede ser negativo"
                else -> null
            }
        )
    }
}