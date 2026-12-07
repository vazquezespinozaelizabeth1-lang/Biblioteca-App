package com.example.biblioteca.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.biblioteca.data.Libro
import com.example.biblioteca.domain.ErroresLibro
import com.example.biblioteca.domain.ValidadorLibro
import com.example.biblioteca.ui.components.CampoFormulario
import com.example.biblioteca.ui.viewmodel.LibroViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioLibroScreen(
    viewModel: LibroViewModel,
    libroId: Int,
    onVolver: () -> Unit
) {
    val esEdicion = libroId != -1

    var titulo by rememberSaveable { mutableStateOf("") }
    var autor by rememberSaveable { mutableStateOf("") }
    var isbn by rememberSaveable { mutableStateOf("") }
    var genero by rememberSaveable { mutableStateOf("") }
    var anio by rememberSaveable { mutableStateOf("") }
    var ejemplares by rememberSaveable { mutableStateOf("") }
    var errores by remember { mutableStateOf(ErroresLibro()) }

    LaunchedEffect(libroId) {
        if (esEdicion) {
            viewModel.obtenerPorId(libroId)?.let {
                titulo = it.titulo
                autor = it.autor
                isbn = it.isbn
                genero = it.genero
                anio = it.anioPublicacion.toString()
                ejemplares = it.ejemplares.toString()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (esEdicion) "Editar libro" else "Nuevo libro") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CampoFormulario(titulo, { titulo = it }, "Título *", errores.titulo)
            CampoFormulario(autor, { autor = it }, "Autor *", errores.autor)
            CampoFormulario(
                isbn, { isbn = it }, "ISBN (opcional)", errores.isbn,
                teclado = KeyboardType.Number
            )
            CampoFormulario(genero, { genero = it }, "Género *", errores.genero)
            CampoFormulario(
                anio, { anio = it }, "Año de publicación *", errores.anio,
                teclado = KeyboardType.Number
            )
            CampoFormulario(
                ejemplares, { ejemplares = it }, "Ejemplares *", errores.ejemplares,
                teclado = KeyboardType.Number
            )

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    val resultado = ValidadorLibro.validar(
                        titulo, autor, isbn, genero, anio, ejemplares
                    )
                    errores = resultado
                    if (!resultado.hayErrores) {
                        viewModel.guardar(
                            Libro(
                                id = if (esEdicion) libroId else 0,
                                titulo = titulo.trim(),
                                autor = autor.trim(),
                                isbn = isbn.trim(),
                                genero = genero.trim(),
                                anioPublicacion = anio.trim().toInt(),
                                ejemplares = ejemplares.trim().toInt()
                            ),
                            esEdicion
                        )
                        onVolver()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (esEdicion) "Guardar cambios" else "Registrar libro")
            }
        }
    }
}