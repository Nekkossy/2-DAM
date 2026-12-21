package com.example.examencomposealejandra.ui.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.examencomposealejandra.di.AppModule
import com.example.examencomposealejandra.domain.model.Libro
import com.example.examencomposealejandra.domain.model.Persona
import com.example.examencomposealejandra.ui.theme.ExamenComposeAlejandraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamenComposeAlejandraTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainPantalla(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun MainPantalla(modifier: Modifier = Modifier) {
    val viewModel: MainViewModel = viewModel(
        factory = MainViewModelFactory(AppModule.obtenerPersonasUseCase)
    )
    val state by viewModel.state.collectAsStateWithLifecycle()

    MainPantallaContent(
        state = state,
        onSelectPersona = viewModel::onSelectPersona,
        onSelectLibro = viewModel::onSelectLibro,
        modifier = modifier
    )
}

@Composable
fun MainPantallaContent(
    state: MainState,
    onSelectPersona: (Persona) -> Unit,
    onSelectLibro: (Libro) -> Unit,
    modifier: Modifier = Modifier
) {

    Column(modifier = modifier) {

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(state.personas, key = { it.id }) { persona ->
                Card(
                    onClick = { onSelectPersona(persona) },
                    colors = CardDefaults.cardColors(
                        containerColor = if (persona.id == state.personaSeleccionada?.id)
                            MaterialTheme.colorScheme.primaryContainer
                        else MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Text(text = persona.nombre, modifier = Modifier.padding(12.dp))
                }
            }
        }
        Text("Libro seleccionado: ${state.libroSeleccionado?.titulo ?: "Ninguno"}")
        val seleccionada = state.personaSeleccionada

        if (seleccionada == null || seleccionada.libros.isEmpty()) {
            Text("No hay libros")
        } else {
            LazyColumn {
                items(seleccionada.libros, key = { it.id }) { libro ->
                    Text(
                        "${libro.titulo} - ${libro.autor}",
                        modifier = Modifier.clickable { onSelectLibro(libro) }
                    )
                }

            }
        }

    }
}