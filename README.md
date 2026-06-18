# Lemonade App

Una aplicación interactiva para Android desarrollada con Jetpack Compose que simula de manera divertida y visual el proceso de hacer y disfrutar de una limonada fresca.

## 📝 Descripción del Proyecto

Este proyecto forma parte del Curso de Android de Google y tiene como objetivo principal enseñar los conceptos básicos del manejo de estados (`state`) y la interactividad en la interfaz de usuario utilizando **Jetpack Compose** y **Material Design 3**.

La aplicación guía al usuario a través de 4 etapas secuenciales, donde cada acción actualiza dinámicamente la pantalla:
1. **Seleccionar el limón:** Tocar el árbol de limones para obtener un limón fresco.
2. **Exprimir el limón:** Presionar repetidamente el limón (entre 2 y 4 veces de forma aleatoria) hasta exprimirlo por completo.
3. **Beber la limonada:** Tocar el vaso lleno para disfrutar de la refrescante limonada.
4. **Reiniciar:** Tocar el vaso vacío para volver a empezar el ciclo.

### 📸 Capturas de Pantalla

<p align="center">
  <img src="img/img.png" width="22%" title="Paso 1: Seleccionar el limón" />
  <img src="img/img_1.png" width="22%" title="Paso 2: Exprimir el limón" />
  <img src="img/img_2.png" width="22%" title="Paso 3: Beber la limonada" />
  <img src="img/img_3.png" width="22%" title="Paso 4: Reiniciar" />
</p>

---

## 🚀 Características Principales

- **Gestión de Estados Dinámicos:** Implementación de `remember` y `mutableStateOf` para gestionar el progreso y el flujo de pantallas de forma reactiva.
- **Lógica Aleatoria:** El número de toques requeridos para exprimir el limón se genera aleatoriamente en cada ciclo (entre 2 y 4 toques).
- **Diseño Moderno:** Interfaz estilizada usando **Material 3**, que incluye un `Scaffold` con una barra superior alineada al centro (`CenterAlignedTopAppBar`) y botones interactivos personalizados.
- **Soporte Edge-to-Edge:** Configuración adaptada por completo a pantallas modernas de extremo a extremo.

---

## 🛠️ Tecnologías y Herramientas Utilizadas

- **Lenguaje de programación:** Kotlin
- **Framework de UI:** Jetpack Compose (Material 3)
- **Sistema de construcción:** Gradle (Kotlin DSL - `.gradle.kts`)
- **Arquitectura:** ComponentActivity con funciones composables modulares e independientes.

---

## 📂 Estructura del Código Clave

- **`MainActivity.kt`**: Contiene la lógica y la interfaz principal de la aplicación.
  - `LemonadeScaffol()`: Configura la barra superior y la estructura de la pantalla.
  - `LemonadaApp()`: Controla los pasos del flujo (`step`) y el contador dinámico (`exprimirCuenta`).
  - `DiceWithButtonAndImage()`: Componente reutilizable y modular para los botones interactivos con imagen y texto adaptables.

---

## 📲 Cómo Ejecutar el Proyecto

1. **Clonar el repositorio:**
   ```bash
   git clone <URL_DE_TU_REPOSITORIO>
   ```
2. **Abrir en Android Studio:**
   - Abre Android Studio.
   - Selecciona **File > Open** y elige la carpeta raíz del proyecto.
3. **Sincronizar Gradle:**
   - Deja que Android Studio descargue las dependencias y sincronice el proyecto de manera automática.
4. **Ejecutar la app:**
   - Conecta un dispositivo físico con la depuración USB activa o inicia un emulador de Android.
   - Haz clic en el botón **Run** (ícono de reproducir) en la barra de herramientas superior.
