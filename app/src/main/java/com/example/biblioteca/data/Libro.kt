package com.example.biblioteca.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "libros")
data class Libro(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titulo: String,
    val autor: String,
    val isbn: String,
    val genero: String,
    val anioPublicacion: Int,
    val ejemplares: Int
)