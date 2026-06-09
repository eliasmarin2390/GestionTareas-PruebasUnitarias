# Explicación de la Prueba Negativa (Actividad 6)

## Por qué falla la prueba
La prueba `pruebaQueFallaIntencionalmente` en la clase `PruebaNegativaTest` falla porque realiza una aserción incorrecta de forma deliberada. Se agrega una sola tarea al `TareaManager` y luego se compara el resultado de `contarTareasPendientes()` con el valor **5**. 

Dado que el método `contarTareasPendientes()` funciona correctamente, devuelve **1**, lo que no coincide con el valor esperado de **5** definido en el test.

## Cuál es el resultado esperado
- **Resultado obtenido por el código:** 1 (la cantidad real de tareas agregadas).
- **Resultado esperado por la prueba:** 5 (valor arbitrario para forzar el fallo).

El fallo en JUnit se verá de la siguiente manera:
`java.lang.AssertionError: La cantidad de tareas pendientes debería ser 5 (Falla intencional) Expected :5 Actual :1`

## Cómo corregir el error
Para que la prueba pase, se debe ajustar el valor esperado en la aserción para que coincida con la lógica de negocio real:

```kotlin
@Test
fun pruebaCorregida() {
    val taskManager = TareaManager()
    taskManager.agregarTarea(Tarea(1, "Tarea de prueba", ""))
    
    // Cambiar el valor esperado de 5 a 1
    assertEquals(1, taskManager.contarTareasPendientes())
}
```
O bien, agregar 4 tareas adicionales antes de realizar la aserción si el objetivo realmente era tener 5 tareas.
