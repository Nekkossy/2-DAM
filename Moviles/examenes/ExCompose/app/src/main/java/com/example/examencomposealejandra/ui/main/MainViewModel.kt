package com.example.examencomposealejandra.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.examencomposealejandra.domain.model.Libro
import com.example.examencomposealejandra.domain.model.Persona
import com.example.examencomposealejandra.domain.useCases.ObtenerPersonasUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(
    private val obtenerPersonasUseCase: ObtenerPersonasUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(MainState())
    val state: StateFlow<MainState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val lista = obtenerPersonasUseCase.obtenerPersonas()
            _state.update { it.copy(personas = lista) }
        }
    }
    fun onSelectPersona(persona: Persona){
        _state.update { it.copy(personaSeleccionada = persona, libroSeleccionado = null) }
    }

    fun onSelectLibro(libro: Libro){
        _state.update { it.copy(libroSeleccionado = libro) }
    }
}

class MainViewModelFactory(
    private val obtenerPersonasUseCase: ObtenerPersonasUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(
                obtenerPersonasUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}