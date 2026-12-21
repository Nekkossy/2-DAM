package com.example.examencomposealejandra.ui.main

import com.example.examencomposealejandra.domain.model.Libro
import com.example.examencomposealejandra.domain.model.Persona

data class MainState(
    val personas: List<Persona> = emptyList(),
    val personaSeleccionada: Persona? = null,
    val libroSeleccionado: Libro? = null
)
