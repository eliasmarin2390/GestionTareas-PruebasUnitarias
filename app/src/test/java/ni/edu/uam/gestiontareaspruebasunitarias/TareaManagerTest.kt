package ni.edu.uam.gestiontareaspruebasunitarias

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Actividad 4: Pruebas Unitarias para TareaManager
 */
class TareaManagerTest {

    private lateinit var taskManager: TareaManager

    @Before
    fun setUp() {
        taskManager = TareaManager()
    }

    @Test
    fun `agregar una tarea incrementa el tamaño de la lista`() {
        val tarea = Tarea(1, "Test Tarea", "Descripción")
        taskManager.agregarTarea(tarea)
        assertEquals(1, taskManager.tareas.size)
    }

    @Test
    fun `eliminar una tarea la quita de la lista`() {
        val tarea = Tarea(1, "Test Tarea", "Descripción")
        taskManager.agregarTarea(tarea)
        taskManager.eliminarTarea(1)
        assertTrue(taskManager.tareas.isEmpty())
    }

    @Test
    fun `marcar una tarea como completada cambia su estado`() {
        val tarea = Tarea(1, "Test Tarea", "Descripción", EstadoTarea.PENDIENTE)
        taskManager.agregarTarea(tarea)
        taskManager.marcarTareaComoCompletada(1)
        assertEquals(EstadoTarea.COMPLETADA, taskManager.tareas[0].estado)
    }

    @Test
    fun `contar tareas pendientes retorna el valor correcto`() {
        taskManager.agregarTarea(Tarea(1, "Tarea 1", "", EstadoTarea.PENDIENTE))
        taskManager.agregarTarea(Tarea(2, "Tarea 2", "", EstadoTarea.COMPLETADA))
        taskManager.agregarTarea(Tarea(3, "Tarea 3", "", EstadoTarea.PENDIENTE))
        
        assertEquals(2, taskManager.contarTareasPendientes())
    }

    @Test
    fun `lista vacia retorna cero pendientes`() {
        assertEquals(0, taskManager.contarTareasPendientes())
    }
}
