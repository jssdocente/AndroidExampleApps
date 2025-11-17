# 🚀 Aplicación de Contador con ViewModel en Jetpack Compose (Material Design 3) 🚀

## 🎯 ¿Qué hace esta aplicación?

Es una aplicación de contador muy simple:
1.  Muestra un número en pantalla.
2.  Tiene un botón para `Incrementar` el número.
3.  Tiene un botón para `Resetear` el número a cero.

## ✨ El "Gran Truco" que aprenderás: El ViewModel

Imagina que estás usando la aplicación y has incrementado el contador a `15`. De repente, ¡giras el teléfono! 🔄

**¿Qué esperarías que pasara?**

Normalmente, sin un `ViewModel`, el contador volvería a `0`. Esto sucede porque cuando giras la pantalla, Android destruye y vuelve a crear la `Activity` (y con ella, todos los datos que tenía). ¡Es un problema!

**Con `ViewModel`, tu contador se mantiene en `15` aunque gires la pantalla.**

### ¿Cómo lo consigue el `ViewModel`?

El `ViewModel` es como una "caja de memoria" especial para la pantalla de tu aplicación. Esta caja es lo suficientemente inteligente como para sobrevivir a esos cambios de configuración (como girar la pantalla).

Así, tu pantalla (la interfaz de usuario, o UI) solo tiene que hacer dos cosas:
1.  **Preguntar al `ViewModel`**: "¿Cuál es el número actual?"
2.  **Decirle al `ViewModel`**: "¡Incrementa el número!" o "¡Resetea el número!"

El `ViewModel` se encarga de guardar y gestionar el número, y de avisar a la pantalla cuando el número cambia para que pueda actualizarse.

## 🛠️ Conceptos Técnicos Clave

### 1. **Arquitectura de Aplicaciones (¡La Receta de Google!)**

Google nos da una "receta" sobre cómo organizar el código de nuestras aplicaciones Android para que sean:
*   **Fáciles de entender:** Cada parte tiene un trabajo claro.
*   **Fáciles de probar:** Podemos probar cada parte por separado.
*   **Fáciles de mantener:** Hacer cambios o añadir funciones es más simple.

Esta receta se basa en "capas":
*   **Capa de UI (Interfaz de Usuario):** Es lo que ves y con lo que interactúas (botones, textos). En Jetpack Compose, son tus `Composable`s.
*   **Capa de Datos:** Se encarga de guardar y obtener la información (por ejemplo, el número del contador, o datos de una base de datos).
*   **ViewModel (El Puente):** Actúa como un puente inteligente entre tu UI y tus datos. Recibe las peticiones de la UI (ej. "incrementar") y gestiona los datos, notificando a la UI de los cambios.

### 2. **Jetpack Compose**

Es el **sistema moderno de Android para construir interfaces de usuario (UI)**.
*   En lugar de describir la UI en archivos XML (como antes), ahora la describes directamente con código Kotlin.
*   Es **declarativo**: describes cómo debe verse tu UI para un estado dado, y Compose se encarga de que se vea así. Si el estado cambia, Compose "redibuja" (recompone) solo las partes necesarias.

### 3. **Material Design 3**

Es el **sistema de diseño visual de Google**. Define cómo deben verse y sentirse los elementos de tu UI (botones, barras, colores, tipografías) para que tu aplicación se vea moderna, atractiva y coherente con otras aplicaciones Android.

### 4. **`ViewModel`**

Ya lo hemos explicado arriba, ¡pero es tan importante que lo repetimos!
*   Una clase que guarda y gestiona los datos de la UI.
*   **Sobrevive a los cambios de configuración** (como girar la pantalla).
*   **Separa responsabilidades**: La UI muestra, el ViewModel gestiona.

### 5. **`StateFlow` y `MutableStateFlow`**

*   Imagina que tienes un canal de noticias. Cada vez que hay una noticia nueva, la gente que está suscrita a ese canal la recibe.
*   `MutableStateFlow` es el "canal de noticias" interno de tu `ViewModel` donde se publican los cambios del contador. `Mutable` significa que el ViewModel puede "publicar" nuevas noticias (cambiar el valor).
*   `StateFlow` es la versión "solo lectura" de ese canal de noticias que la UI "observa". La UI puede "leer" la noticia actual, pero no puede publicar nuevas noticias en el canal.
*   `collectAsState()` en Compose es como "suscribirse" a este canal para que tu UI se actualice automáticamente con las últimas noticias (valores del contador).

### 6. **`viewModelScope`**

*   Cuando tu `ViewModel` necesita hacer tareas que pueden tardar un poco (como ir a buscar datos a Internet), usa `viewModelScope`.
*   Es un "campo de juego" seguro para esas tareas. Cuando tu `ViewModel` ya no se necesita, Android limpia automáticamente todas las tareas que se estén ejecutando en este `scope`, evitando problemas de rendimiento y memoria.

## 🚀 ¡A practicar!

1.  Abre el proyecto en Android Studio.
2.  Asegúrate de tener la dependencia de `lifecycle-viewmodel-compose` en tu `build.gradle.kts` (Module: app).
3.  Ejecuta la aplicación en un emulador o en tu dispositivo.
4.  Incrementa el contador.
5.  **¡Gira la pantalla!** (En el emulador, suele ser `Ctrl` + flecha izquierda/derecha).
6.  Observa cómo el contador **mantiene su valor**, ¡gracias al `ViewModel`!