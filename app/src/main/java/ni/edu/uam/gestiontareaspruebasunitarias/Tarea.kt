package ni.edu.uam.gestiontareaspruebasunitarias

/**
 * Actividad 1: Modelo de Tarea
 */
data class Tarea(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val estado: EstadoTarea = EstadoTarea.PENDIENTE
)

enum class EstadoTarea {
    COMPLETADA,
    PENDIENTE
}
