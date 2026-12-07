package com.example.biblioteca.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface LibroDao {
    @Insert
    suspend fun insertar(libro: Libro)

    @Update
    suspend fun actualizar(libro: Libro)

    @Delete
    suspend fun eliminar(libro: Libro)

    @Query("SELECT * FROM libros ORDER BY titulo COLLATE NOCASE ASC")
    fun obtenerTodos(): Flow<List<Libro>>

    @Query("SELECT * FROM libros WHERE id = :id")
    suspend fun obtenerPorId(id: Int): Libro?
}