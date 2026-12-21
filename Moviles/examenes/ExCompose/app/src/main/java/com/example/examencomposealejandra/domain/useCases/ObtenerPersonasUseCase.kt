package com.example.examencomposealejandra.domain.useCases

import com.example.examencomposealejandra.data.BibliotecaRepository

class ObtenerPersonasUseCase {
    fun obtenerPersonas() = BibliotecaRepository.obtenerPersonas()
}