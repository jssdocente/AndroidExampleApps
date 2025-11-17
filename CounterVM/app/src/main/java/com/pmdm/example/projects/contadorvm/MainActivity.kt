package com.pmdm.example.projects.contadorvm
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// IMPORTANTE: Esta es la importación clave para usar ViewModel en Jetpack Compose.
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pmdm.example.projects.contadorvm.state.CounterViewModel
import com.pmdm.example.projects.contadorvm.ui.theme.ContadorVMTheme

/**
 * ## Clase: MainActivity
 * Es el punto de entrada principal de nuestra aplicación Android.
 * Aquí es donde configuramos la UI de nuestra app utilizando Jetpack Compose.
 */

/**
 * ## Composable: CounterApp()
 * Este Composable actúa como el contenedor principal de nuestra aplicación de contador.
 * Utiliza `Scaffold` para implementar la estructura básica de Material Design 3.
 */
@OptIn(ExperimentalMaterial3Api::class) // Necesario para usar TopAppBar de Material 3
@Composable
fun CounterApp() {
    /**
     * `Scaffold` (andamio) proporciona una estructura estándar para la pantalla,
     * como una barra superior (TopAppBar), una barra inferior, un FAB, etc.
     * Siguiendo los principios de Material Design 3.
     */
    Scaffold(
        topBar = {
            /**
             * `TopAppBar` es la barra superior de nuestra aplicación.
             * Muestra el título de la app.
             * Los colores se obtienen del `MaterialTheme` actual para una apariencia coherente.
             */
            TopAppBar(
                title = { Text("Contador con ViewModel") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer, // Color de fondo de la barra
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer // Color del texto del título
                )
            )
        }
    ) { paddingValues ->
        // `paddingValues` es un parámetro que `Scaffold` nos da para asegurarnos de que el contenido
        // no se superponga con la barra superior o inferior. Es crucial aplicarlo.
        CounterScreen(
            modifier = Modifier.padding(paddingValues) // Aplicamos el padding al contenido de la pantalla.
        )
    }
}

/**
 * ## Composable: CounterScreen()
 * Esta es la pantalla principal donde se muestra el contador y los botones.
 * Aquí es donde interactuamos directamente con nuestro `CounterViewModel`.
 *
 * @param modifier Un Modifier opcional para personalizar el diseño del Composable.
 * @param viewModel Una instancia de `CounterViewModel`.
 *                  `viewModel()` es una función de Compose que se encarga de crear o recuperar
 *                  una instancia de `CounterViewModel` que sobrevive a los cambios de configuración.
 *                  ¡Esta es la clave para que nuestro contador no se resetee al girar la pantalla!
 */
@Composable
fun CounterScreen(
    modifier: Modifier = Modifier,
    viewModel: CounterViewModel = viewModel() // <--- ¡Aquí es donde obtenemos nuestro ViewModel!
) {
    /**
     * `val count by viewModel.count.collectAsState()`
     *
     * **¿Qué hace esto?**
     * 1.  `viewModel.count`: Accedemos al `StateFlow` `count` que expusimos en nuestro ViewModel.
     * 2.  `.collectAsState()`: Esta función "observa" el `StateFlow`. Cada vez que el valor de `count`
     *     cambie en el `ViewModel`, este Composable `CounterScreen` se "recompondrá"
     *     (se volverá a dibujar) automáticamente con el nuevo valor.
     * 3.  `val count by`: Usamos la delegación `by` para que `count` sea directamente el valor del State,
     *     sin tener que escribir `count.value` cada vez.
     *
     * En resumen, esto es cómo la UI (Composable) se entera de los cambios en los datos del ViewModel.
     */
    val count by viewModel.count.collectAsState()

    // Un `Column` organiza sus elementos hijos verticalmente.
    Column(
        modifier = modifier
            .fillMaxSize() // Ocupa todo el espacio disponible
            .padding(16.dp), // Añade un padding alrededor del contenido
        verticalArrangement = Arrangement.Center, // Centra los elementos verticalmente
        horizontalAlignment = Alignment.CenterHorizontally // Centra los elementos horizontalmente
    ) {
        /**
         * `Text` para mostrar el valor actual del contador.
         * El texto incluye el valor de nuestra variable `count`, que se actualiza
         * automáticamente cuando el ViewModel cambia.
         */
        Text(
            text = "Contador: $count",
            fontSize = 48.sp, // Tamaño de fuente grande
            modifier = Modifier.padding(bottom = 32.dp), // Espacio debajo del texto
            color = MaterialTheme.colorScheme.primary // Color del texto principal del tema
        )

        // Un `Row` organiza sus elementos hijos horizontalmente.
        Row(
            modifier = Modifier.fillMaxWidth(), // Ocupa todo el ancho disponible
            horizontalArrangement = Arrangement.SpaceAround // Distribuye los elementos con espacio equitativo entre ellos
        ) {
            /**
             * `Button` para incrementar el contador.
             * Cuando se hace click, llamamos a la función `incrementCount()` de nuestro `viewModel`.
             * La UI NO cambia directamente el contador, solo le PIDE al ViewModel que lo haga.
             */
            Button(onClick = { viewModel.incrementCount() }) {
                Text("Incrementar")
            }

            /**
             * `Button` para resetear el contador.
             * De manera similar, llamamos a la función `resetCount()` del `viewModel`.
             */
            Button(onClick = { viewModel.resetCount() }) {
                Text("Resetear")
            }
        }
    }
}

/**
 * ## Composable: CounterPreview()
 * Función de vista previa para ver cómo se verá nuestro `CounterApp` en Android Studio
 * sin necesidad de ejecutarlo en un emulador o dispositivo real.
 */
@Preview(showBackground = true) // Muestra un fondo para la vista previa
@Composable
fun CounterPreview() {
    ContadorVMTheme {
        CounterApp()
    }
}