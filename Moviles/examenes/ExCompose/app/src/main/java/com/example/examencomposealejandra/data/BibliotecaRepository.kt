package com.example.examencomposealejandra.data

import com.example.examencomposealejandra.domain.model.Libro
import com.example.examencomposealejandra.domain.model.Persona

object BibliotecaRepository {
    private val personas = mutableListOf(
        Persona(
            id = 1,
            nombre = "Lucía",
            libros = listOf(
                Libro(1, "El nombre del viento", "Patrick Rothfuss", true, "Fantasía"),
                Libro(2, "Dune", "Frank Herbert", false, "Ciencia ficción"),
                Libro(3, "Fundación", "Isaac Asimov", true, "Aventura"),
                Libro(4, "El Hobbit", "J.R.R. Tolkien", false, "Fantasía"),
                Libro(5, "Neuromante", "William Gibson", true, "Aventura")
            )
        ),

        Persona(
            id = 2,
            nombre = "Marcos",
            libros = listOf(
                Libro(1, "El nombre del viento", "Patrick Rothfuss", true, "Fantasía"),
                Libro(2, "Dune", "Frank Herbert", false, "Ciencia ficción")
            )
        ),

        Persona(
            id = 3,
            nombre = "Sofía",
            libros = listOf(
                Libro(1, "El nombre del viento", "Patrick Rothfuss", true, "Fantasía"),
                Libro(2, "Dune", "Frank Herbert", false, "Ciencia ficción"),
                Libro(3, "Fundación", "Isaac Asimov", true, "Aventura"),
                Libro(4, "El Hobbit", "J.R.R. Tolkien", false, "Fantasía"),
                Libro(5, "Neuromante", "William Gibson", true, "Aventura"),
                Libro(6, "El Hobbit", "J.R.R. Tolkien", false, "Fantasía"),
                Libro(7, "Neuromante", "William Gibson", true, "Aventura")
            )
        ),

        Persona(
            id = 4,
            nombre = "Daniel",
            libros = listOf(
                Libro(1, "El nombre del viento", "Patrick Rothfuss", true, "Fantasía")
            )
        )
    )
    fun obtenerPersonas(): List<Persona> = personas.toList()
    fun borrarLibro(personaId: Int, libroId: Int){

    }
}
