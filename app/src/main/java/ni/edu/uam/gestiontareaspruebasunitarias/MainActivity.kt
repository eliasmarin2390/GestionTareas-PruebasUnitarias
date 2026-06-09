package ni.edu.uam.gestiontareaspruebasunitarias

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.SortByAlpha
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ni.edu.uam.gestiontareaspruebasunitarias.ui.theme.GestionTareasPruebasUnitariasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GestionTareasPruebasUnitariasTheme {
                TaskApp()
            }
        }
    }
}

@Composable
fun TaskApp() {
    val taskManager = remember { TareaManager() }
    val tareasState = remember { mutableStateListOf<Tarea>() }
    var nuevoTitulo by remember { mutableStateOf("") }
    var proximoId by remember { mutableStateOf(1) }

    // Estado para Actividad 7
    var filtroSeleccionado by remember { mutableStateOf<EstadoTarea?>(null) }
    var ordenAlfabetico by remember { mutableStateOf(false) }

    val tareasFiltradas by remember(tareasState, filtroSeleccionado, ordenAlfabetico) {
        derivedStateOf {
            var lista = if (filtroSeleccionado == null) {
                tareasState.toList()
            } else {
                tareasState.filter { it.estado == filtroSeleccionado }
            }

            if (ordenAlfabetico) {
                lista = lista.sortedBy { it.titulo.lowercase() }
            }
            lista
        }
    }

    val porcentajeCompletado by remember(tareasState) {
        derivedStateOf {
            if (tareasState.isEmpty()) 0f
            else (tareasState.count { it.estado == EstadoTarea.COMPLETADA }.toFloat() / tareasState.size.toFloat())
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            Column(modifier = Modifier.padding(16.dp)) {
                Spacer(modifier = Modifier.height(32.dp))
                Text(
                    text = "Gestión de Tareas",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            // Actividad 7: Mostrar porcentaje de tareas completadas
            Text(
                text = "Progreso: ${(porcentajeCompletado * 100).toInt()}%",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(4.dp))
            LinearProgressIndicator(
                progress = { porcentajeCompletado },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("barra_progreso"),
                strokeCap = StrokeCap.Round
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = nuevoTitulo,
                onValueChange = { nuevoTitulo = it },
                label = { Text("Título de la tarea") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("input_titulo")
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    if (nuevoTitulo.isNotBlank()) {
                        val tarea = Tarea(proximoId++, nuevoTitulo, "Descripción pendiente")
                        taskManager.agregarTarea(tarea)
                        tareasState.add(tarea)
                        nuevoTitulo = ""
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("boton_agregar")
            ) {
                Text("Agregar Tarea")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Actividad 7: Filtros y Orden
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    FilterChip(
                        selected = filtroSeleccionado == null,
                        onClick = { filtroSeleccionado = null },
                        label = { Text("Todas") },
                        modifier = Modifier.testTag("filtro_todas")
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    FilterChip(
                        selected = filtroSeleccionado == EstadoTarea.PENDIENTE,
                        onClick = { filtroSeleccionado = EstadoTarea.PENDIENTE },
                        label = { Text("Pendientes") },
                        modifier = Modifier.testTag("filtro_pendientes")
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    FilterChip(
                        selected = filtroSeleccionado == EstadoTarea.COMPLETADA,
                        onClick = { filtroSeleccionado = EstadoTarea.COMPLETADA },
                        label = { Text("Hechas") },
                        modifier = Modifier.testTag("filtro_completadas")
                    )
                }

                IconButton(
                    onClick = { ordenAlfabetico = !ordenAlfabetico },
                    modifier = Modifier.testTag("boton_ordenar")
                ) {
                    Icon(
                        Icons.Default.SortByAlpha,
                        contentDescription = "Ordenar alfabéticamente",
                        tint = if (ordenAlfabetico) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            val pendientesCount = tareasState.count { it.estado == EstadoTarea.PENDIENTE }
            Text(
                text = "Tareas pendientes: $pendientesCount",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.testTag("contador_pendientes")
            )

            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(tareasFiltradas, key = { it.id }) { tarea ->
                    TaskItem(
                        tarea = tarea,
                        onComplete = {
                            taskManager.marcarTareaComoCompletada(tarea.id)
                            val index = tareasState.indexOfFirst { it.id == tarea.id }
                            if (index != -1) {
                                tareasState[index] = tareasState[index].copy(estado = EstadoTarea.COMPLETADA)
                            }
                        },
                        onDelete = {
                            taskManager.eliminarTarea(tarea.id)
                            tareasState.removeIf { it.id == tarea.id }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun TaskItem(
    tarea: Tarea,
    onComplete: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .testTag("tarea_item_${tarea.id}")
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = tarea.estado == EstadoTarea.COMPLETADA,
                onCheckedChange = { if (it) onComplete() },
                modifier = Modifier.testTag("checkbox_${tarea.id}")
            )
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = tarea.titulo,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = if (tarea.estado == EstadoTarea.COMPLETADA) "Completada" else "Pendiente",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            // Actividad 3: Botón para eliminar tareas
            IconButton(
                onClick = onDelete,
                modifier = Modifier.testTag("boton_eliminar_${tarea.id}")
            ) {
                Icon(Icons.Default.Delete, contentDescription = "Eliminar tarea")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskAppPreview() {
    GestionTareasPruebasUnitariasTheme {
        TaskApp()
    }
}
