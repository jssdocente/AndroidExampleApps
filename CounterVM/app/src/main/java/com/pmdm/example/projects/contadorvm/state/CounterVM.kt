package com.pmdm.example.projects.contadorvm.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * ## Clase: CounterViewModel
 *
 * **¿Qué es un ViewModel?**
 * Un ViewModel es una clase que está diseñada para almacenar y gestionar los datos relacionados con la interfaz de usuario (UI)
 * de una manera consciente del ciclo de vida. Esto significa que los datos almacenados aquí NO se pierden
 * cuando la pantalla cambia de configuración (por ejemplo, cuando giras el teléfono y la pantalla se recrea).
 *
 * **¿Por qué es importante?**
 * 1.  **Persistencia:** Mantiene tus datos seguros durante cambios como rotaciones de pantalla.
 * 2.  **Separación de Responsabilidades:** La UI (tus Composables) solo se encarga de MOSTRAR los datos
 *     y el ViewModel se encarga de GESTIONAR la lógica y el estado de esos datos.
 *     Esto hace que el código sea más limpio, fácil de entender y de probar.
 */
class CounterViewModel : ViewModel() {

    /**
     * `_count` es un `MutableStateFlow`.
     *
     * **¿Qué es un MutableStateFlow?**
     * Imagina que es una "caja" donde guardamos nuestro número del contador.
     * Esta "caja" tiene una particularidad: cuando el número dentro cambia,
     * automáticamente "avisa" a todos los que estén mirando, para que puedan actualizarse.
     * `Mutable` significa que podemos cambiar su valor (lo usamos internamente en el ViewModel).
     * Lo inicializamos en `0`.
     */
    private val _count = MutableStateFlow(0)

    /**
     * `count` es un `StateFlow` (inmutable).
     *
     * **¿Por qué tenemos dos (`_count` y `count`)?**
     * `_count` (el mutable) lo usamos internamente en el ViewModel para cambiar el valor.
     * `count` (este, que es inmutable) es el que EXPOEMOS a la UI.
     * Esto significa que la UI puede LEER el valor del contador y reaccionar a sus cambios,
     * pero NO puede cambiarlo directamente. Para cambiarlo, la UI debe llamar a las funciones
     * específicas del ViewModel (como `incrementCount()` o `resetCount()`).
     * Es una buena práctica para asegurar que el estado solo se modifica de forma controlada.
     */
    val count: StateFlow<Int> = _count

    /**
     * ## Función: incrementCount()
     *
     * Incrementa el valor actual del contador en 1.
     *
     * `viewModelScope.launch { ... }`:
     *   `viewModelScope` es un "ámbito" especial para Corrutinas (procesos ligeros asíncronos)
     *   que está atado a la vida del ViewModel. Esto significa que cualquier tarea que iniciemos aquí
     *   se cancelará automáticamente cuando el ViewModel ya no sea necesario,
     *   evitando problemas de memoria.
     *   Aunque para una operación simple de sumar un número no es estrictamente necesario,
     *   es una excelente práctica usarlo para cualquier operación que pueda tardar (como pedir datos a internet).
     */
    fun incrementCount() {
        viewModelScope.launch {
            _count.value = _count.value + 1
        }
    }

    /**
     * ## Función: resetCount()
     *
     * Resetea el valor actual del contador a 0.
     *
     * Al igual que `incrementCount()`, usa `viewModelScope.launch` para una gestión segura
     * de las operaciones asíncronas.
     */
    fun resetCount() {
        viewModelScope.launch {
            _count.value = 0
        }
    }
}