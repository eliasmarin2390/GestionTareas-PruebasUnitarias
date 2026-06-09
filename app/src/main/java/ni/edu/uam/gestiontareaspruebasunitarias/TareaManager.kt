package ni.edu.uam.gestiontareaspruebasunitarias

/**
 * Actividad 2: Administrador de Tareas
 */
class TareaManager {
    private val _tareas = mutableListOf<Tarea>()
    val tareas: List<Tarea> get() = _tareas

    fun agregarTarea(tarea: Tarea) {
        _tareas.add(tarea)
    }

    fun eliminarTarea(id: Int) {
        _tareas.removeAll { it.id == id }
    }

    fun marcarTareaComoCompletada(id: Int) {
        val index = _tareas.indexOfFirst { it.id == id }
        if (index != -1) {
            val tarea = _tareas[index]
            _tareas[index] = tarea.copy(estado = EstadoTarea.COMPLETADA)
        }
    }

    fun obtenerTareasPendientes(): List<Tarea> {
        return _tareas.filter { it.estado == EstadoTarea.PENDIENTE }
    }

    fun contarTareasPendientes(): Int {
        return obtenerTareasPendientes().size
    }
}
