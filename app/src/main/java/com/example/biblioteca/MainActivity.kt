package com.example.biblioteca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.biblioteca.data.BibliotecaDatabase
import com.example.biblioteca.data.LibroRepository
import com.example.biblioteca.navigation.AppNavegacion
import com.example.biblioteca.ui.theme.BibliotecaTheme   // <- nombre de tu tema
import com.example.biblioteca.ui.viewmodel.LibroViewModel
import com.example.biblioteca.ui.viewmodel.LibroViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val base = BibliotecaDatabase.obtener(applicationContext)
        val repositorio = LibroRepository(base.libroDao())

        setContent {
            BibliotecaTheme {   // <- nombre de tu tema
                val viewModel: LibroViewModel = viewModel(
                    factory = LibroViewModelFactory(repositorio)
                )
                AppNavegacion(viewModel)
            }
        }
    }
}