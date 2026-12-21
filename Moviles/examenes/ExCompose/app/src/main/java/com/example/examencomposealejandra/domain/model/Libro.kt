package com.example.examencomposealejandra.domain.model

data class Libro(
    val id: Int,
    val titulo: String,
    val autor: String,
    val leido: Boolean,
    val genero: String
)