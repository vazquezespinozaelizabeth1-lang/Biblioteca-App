package com.example.biblioteca.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Libro::class], version = 1, exportSchema = false)
abstract class BibliotecaDatabase : RoomDatabase() {
    abstract fun libroDao(): LibroDao

    companion object {
        @Volatile
        private var INSTANCIA: BibliotecaDatabase? = null

        fun obtener(context: Context): BibliotecaDatabase =
            INSTANCIA ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    BibliotecaDatabase::class.java,
                    "biblioteca.db"
                ).build().also { INSTANCIA = it }
            }
    }
}