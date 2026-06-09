package ni.edu.uam.gestiontareaspruebasunitarias

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Actividad 6: Prueba Negativa
 * Esta prueba fallará intencionalmente.
 */
class PruebaNegativaTest {

    @Test
    fun pruebaQueFallaIntencionalmente() {
        val taskManager = TareaManager()
        taskManager.agregarTarea(Tarea(1, "Tarea de prueba", ""))

        assertEquals("La cantidad de tareas pendientes debería ser 5 (Falla intencional)", 5, taskManager.contarTareasPendientes())
    }
}
