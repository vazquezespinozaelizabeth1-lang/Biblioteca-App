package com.example.biblioteca.data

import kotlinx.coroutines.flow.Flow

class LibroRepository(private val dao: LibroDao) {
    val libros: Flow<List<Libro>> = dao.obtenerTodos()

    suspend fun obtenerPorId(id: Int): Libro? = dao.obtenerPorId(id)

    suspend fun guardar(libro: Libro) {
        if (libro.id == 0) dao.insertar(libro) else dao.actualizar(libro)
    }

    suspend fun eliminar(libro: Libro) = dao.eliminar(libro)
}