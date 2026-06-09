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

    @Test
    fun `obtener tareas filtradas por estado funciona correctamente`() {
        taskManager.agregarTarea(Tarea(1, "A", "", EstadoTarea.PENDIENTE))
        taskManager.agregarTarea(Tarea(2, "B", "", EstadoTarea.COMPLETADA))
        
        val pendientes = taskManager.obtenerTareasFiltradas(EstadoTarea.PENDIENTE)
        val completadas = taskManager.obtenerTareasFiltradas(EstadoTarea.COMPLETADA)
        
        assertEquals(1, pendientes.size)
        assertEquals(1, completadas.size)
        assertEquals("A", pendientes[0].titulo)
        assertEquals("B", completadas[0].titulo)
    }

    @Test
    fun `ordenar tareas alfabeticamente funciona correctamente`() {
        taskManager.agregarTarea(Tarea(1, "Zebra", ""))
        taskManager.agregarTarea(Tarea(2, "Apple", ""))
        taskManager.agregarTarea(Tarea(3, "Banana", ""))
        
        val ordenadas = taskManager.obtenerTareasFiltradas(ordenAlfabetico = true)
        
        assertEquals("Apple", ordenadas[0].titulo)
        assertEquals("Banana", ordenadas[1].titulo)
        assertEquals("Zebra", ordenadas[2].titulo)
    }

    @Test
    fun `calcular porcentaje de completadas retorna valor correcto`() {
        taskManager.agregarTarea(Tarea(1, "1", "", EstadoTarea.COMPLETADA))
        taskManager.agregarTarea(Tarea(2, "2", "", EstadoTarea.PENDIENTE))
        taskManager.agregarTarea(Tarea(3, "3", "", EstadoTarea.PENDIENTE))
        taskManager.agregarTarea(Tarea(4, "4", "", EstadoTarea.COMPLETADA))
        
        // 2 de 4 = 50%
        assertEquals(50f, taskManager.calcularPorcentajeCompletadas(), 0.1f)
    }
}
