package ni.edu.uam.gestiontareaspruebasunitarias

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Actividad 5: Pruebas de Interfaz con Jetpack Compose
 */
@RunWith(AndroidJUnit4::class)
class TaskUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun agregarTarea_apareceEnPantalla() {
        // Campo de entrada acepta texto correctamente
        val titulo = "Comprar pan"
        composeTestRule.onNodeWithTag("input_titulo").performTextInput(titulo)
        
        // Botón Agregar responde al clic correctamente
        composeTestRule.onNodeWithTag("boton_agregar").performClick()
        
        // La tarea aparece en pantalla
        composeTestRule.onNodeWithText(titulo).assertIsDisplayed()
    }

    @Test
    fun eliminarTarea_desapareceDeLaLista() {
        val titulo = "Tarea a eliminar"
        composeTestRule.onNodeWithTag("input_titulo").performTextInput(titulo)
        composeTestRule.onNodeWithTag("boton_agregar").performClick()
        
        // Verificar que existe
        composeTestRule.onNodeWithText(titulo).assertIsDisplayed()
        
        // Eliminar (asumiendo id 1 para la primera tarea)
        composeTestRule.onNodeWithTag("boton_eliminar_1").performClick()
        
        // La tarea desaparece
        composeTestRule.onNodeWithText(titulo).assertDoesNotExist()
    }

    @Test
    fun mostrarPendientes_laCantidadEsCorrecta() {
        // Inicialmente 0
        composeTestRule.onNodeWithTag("contador_pendientes").assertTextContains("Tareas pendientes: 0")
        
        // Agregar 2 tareas
        composeTestRule.onNodeWithTag("input_titulo").performTextInput("Tarea 1")
        composeTestRule.onNodeWithTag("boton_agregar").performClick()
        
        composeTestRule.onNodeWithTag("input_titulo").performTextInput("Tarea 2")
        composeTestRule.onNodeWithTag("boton_agregar").performClick()
        
        // Verificar contador
        composeTestRule.onNodeWithTag("contador_pendientes").assertTextContains("Tareas pendientes: 2")
        
        // Completar una
        composeTestRule.onNodeWithTag("checkbox_1").performClick()
        
        // Verificar contador disminuye
        composeTestRule.onNodeWithTag("contador_pendientes").assertTextContains("Tareas pendientes: 1")
    }
}
