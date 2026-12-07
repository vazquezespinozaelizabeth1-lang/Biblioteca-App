package com.example.biblioteca.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.biblioteca.data.Libro
import com.example.biblioteca.data.LibroRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LibroViewModel(private val repositorio: LibroRepository) : ViewModel() {

    val libros: StateFlow<List<Libro>> = repositorio.libros
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val canalMensajes = Channel<String>(Channel.BUFFERED)
    val mensajes = canalMensajes.receiveAsFlow()

    suspend fun obtenerPorId(id: Int): Libro? = repositorio.obtenerPorId(id)

    fun guardar(libro: Libro, esEdicion: Boolean) {
        viewModelScope.launch {
            try {
                repositorio.guardar(libro)
                canalMensajes.send(
                    if (esEdicion) "Libro actualizado correctamente"
                    else "Libro registrado correctamente"
                )
            } catch (e: Exception) {
                canalMensajes.send("Error al guardar: ${e.message}")
            }
        }
    }

    fun eliminar(libro: Libro) {
        viewModelScope.launch {
            try {
                repositorio.eliminar(libro)
                canalMensajes.send("Libro eliminado")
            } catch (e: Exception) {
                canalMensajes.send("Error al eliminar: ${e.message}")
            }
        }
    }
}

class LibroViewModelFactory(
    private val repositorio: LibroRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        LibroViewModel(repositorio) as T
}