package com.example.examencomposealejandra.domain.model

data class Persona(
    val id: Int,
    val nombre: String,
    val libros: List<Libro> = emptyList()
)