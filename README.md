# DogDex - Guía de Razas de Perros

DogDex es una aplicación Android moderna construida con **Kotlin** y **Jetpack Compose** que utiliza la [TheDogAPI](https://thedogapi.com/) para mostrar información detallada sobre diversas razas de perros. El proyecto sigue una arquitectura por capas (Data - Domain - UI) y aplica las mejores prácticas de desarrollo móvil.

## Características

*   **Listado de Razas:** Visualización de perros en un formato de cuadrícula (Grid) elegante.
*   **Paginación Real:** Navegación por páginas (1-9) para una carga eficiente de datos.
*   **Búsqueda Avanzada:** Buscador inteligente por nombre, grupo de raza, temperamento o ID numérico.
*   **Detalle Estilizado:** Pantalla de detalle inspirada en la Pokédex, con:
    *   Gráficos de "Estadísticas Base" (Energía, Salud, Agilidad, etc.).
    *   Información técnica (Peso, Altura, Origen y Esperanza de vida).
    *   Chips de categoría y tarjetas de temperamento.
*   **Sistema de Favoritos:** Persistencia local con **Room** para guardar tus razas preferidas permanentemente.
*   **Colores Dinámicos:** Las tarjetas cambian de color automáticamente según el grupo de la raza (Trabajo, Sabueso, Juguete, etc.).
*   **Navegación Animada:** Transiciones fluidas de deslizamiento entre pantallas.
*   **Totalmente en Español:** Traducción de temperamentos, grupos y unidades de medida.

## Tecnologías y Librerías

*   **UI:** Jetpack Compose (Material 3)
*   **Networking:** Retrofit 2.11.0 + Gson
*   **Carga de Imágenes:** Coil Compose
*   **Base de Datos:** Room (Persistencia de Favoritos)
*   **Navegación:** Navigation Compose con Animaciones
*   **Arquitectura:** Clean Architecture (Capas) + ViewModel + StateFlow
*   **Procesamiento:** KSP (Kotlin Symbol Processing)

## Estructura del Proyecto

```text
com.example.dogdex
├─ data
│   ├─ local        # Configuración de Room (Database, DAO, Entities)
│   ├─ remote       # Configuración de Retrofit (API Interface, DTOs)
│   └─ repository   # Lógica de datos y traducciones
├─ domain
│   └─ model        # Modelos de datos limpios para la UI
├─ ui
│   ├─ navigation   # Grafo de navegación (AppNav)
│   ├─ screens      # Pantallas (DogDex, Detail, Favorites)
│   └─ theme        # Configuración de colores y tipografía
└─ MainActivity.kt  # Punto de entrada de la aplicación
```

## Requisitos e Instalación

1.  **Android Studio** (Ladybug o superior).
2.  **JDK 11** o superior.
3.  **API Level:** Mínimo 26 (Android 8.0).
4.  **Internet:** Necesario para cargar las imágenes y la lista inicial de razas.

Para ejecutar el proyecto:
1. Clona el repositorio.
2. Abre el proyecto en Android Studio.
3. Sincroniza Gradle (Gradle Sync).
4. Ejecuta en un emulador o dispositivo físico.

##Configuración de API

La aplicación utiliza un Header con una `x-api-key` para la autenticación con TheDogAPI. Esta se encuentra configurada en el archivo `DogApi.kt`.

---
Proyecto desarrollado como ejercicio práctico de Android Moderno siguiendo los patrones de diseño de Google.
