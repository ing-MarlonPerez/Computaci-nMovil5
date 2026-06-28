# 📊 Trabajo Práctico Experimental 3 — Listas y Adaptadores
### 📱 Computación Móvil · Ingeniería en Tecnologías de la Información
#### 🏫 Universidad Estatal de Milagro (UNEMI)

---

```text
               _
              / )
             ( (
   |\___/|    ) )   ______   __    __   _______  ___      ___  __  
   )     (   ( (   /  __  \ |  |  |  | |   ____||   \    /   ||  | 
  =\     /=   ) ) |  |  |  ||  |  |  | |  |__   |    \  /    ||  | 
    )   (    ( (  |  |  |  ||  |  |  | |   __|  |  |\  \/  |  ||  | 
   /     \    ) ) |  `--'  ||  `--'  | |  |____ |  | \__/ |  ||  | 
   (     )   (_/   \______/  \______/  |_______||__|      |__||__| 
  /       \        
  \       /        [  RecyclerView + ViewHolder + Custom Adapters  ]
   \__ __/         
      ))
     //
    ((
     ))
```

---

[![Kotlin Version](https://img.shields.io/badge/Kotlin-1.9.x-blue?style=for-the-badge&logo=kotlin)](https://kotlinlang.org/)
[![Android SDK](https://img.shields.io/badge/Min_SDK-24-green?style=for-the-badge&logo=android)](https://developer.android.com)
[![Target SDK](https://img.shields.io/badge/Target_SDK-34-brightgreen?style=for-the-badge&logo=android)](https://developer.android.com)
[![Gradle](https://img.shields.io/badge/Gradle-8.x-darkblue?style=for-the-badge)](https://gradle.org)

---

## 👥 Integrantes del Grupo (Grupo 5 · C-2)

Tenemos el agrado de presentar a los autores de este proyecto de investigación y desarrollo:

| 👤 Integrante | ✉️ Contacto / Rol |
| :--- | :--- |
| **Patricio Xavier Luque Rodriguez** | Desarrollador Principal & Arquitectura de Vistas |
| **Ronal Fabricio Rojas Cumbicus** | Diseñador UX/UI & Generación de Recursos Gráficos |
| **Wilson Alexander Guaya Balcazar** | Lógica de Negocio & Controladores de Estado |
| **Jorge Daniel Negrete Cadena** | Especialista de Base de Datos y Adaptadores |
| **Antonio Ismael Apolinario Asencio** | QA Engineer & Pruebas Unitarias de Pantallas |

---

## 🎯 Objetivos de la Práctica

Este proyecto tiene como propósito demostrar los conceptos fundamentales del manejo de colecciones y layouts complejos en Android mediante el uso de:
1. **RecyclerView:** Componente óptimo de Android para mostrar conjuntos masivos de datos con un impacto mínimo en memoria.
2. **ViewHolder Pattern:** Patrón de diseño estructural que guarda las referencias de las subvistas del ítem, evitando llamadas excesivas y costosas a `findViewById`.
3. **Múltiples Adaptadores:** Implementación simultánea de adaptadores para la gestión interactiva de tareas pendientes (`TareaAdapter`) y un catálogo comercial con imágenes y metadatos (`ProductoAdapter`).

---

## 🛠️ Arquitectura y Estructura del Código

El proyecto ha sido modularizado siguiendo buenas prácticas de la plataforma Android:

* **`MainActivity.kt`**: Controlador principal de la pantalla que interactúa con la vista (`activity_main.xml`). Alterna dinámicamente entre la lista de tareas y la de productos aplicando estilos táctiles en tiempo real.
* **`Producto.kt`**: Modelo de datos (`data class`) inmutable que encapsula las propiedades de un artículo (Nombre, Imagen, Categoría y Precio).
* **`ProductoAdapter.kt`**: Adaptador personalizado que infla `item_producto.xml` y enlaza de forma optimizada la información de los productos usando el patrón `ViewHolder`.
* **`TareaAdapter.kt`**: Adaptador para cadenas simples de texto enfocado en el despliegue rápido de pendientes inflados en `item_tarea.xml`.

---

## 💻 Guía de Instalación y Pruebas

Sigue estos sencillos pasos para clonar, ejecutar y verificar el proyecto localmente en tu computadora:

### 1. Clonar el Repositorio
Abre tu terminal favorita y ejecuta el siguiente comando:
```bash
git clone https://github.com/tu-usuario/proyecto-unemi-recyclerview.git
```
*(Alternativamente, puedes descargar el proyecto en formato ZIP desde el botón superior de GitHub y descomprimirlo en tu computadora).*

### 2. Abrir en Android Studio
1. Abre **Android Studio** (versión *Hedgehog* o superior recomendada).
2. Selecciona **File > Open** o **Import Project**.
3. Navega hacia la carpeta raíz donde clonaste o descomprimiste el proyecto y presiona **OK**.
4. Espera a que el sistema de construcción **Gradle** finalice la sincronización inicial de dependencias (se requiere conexión a Internet).

### 3. Ejecutar en un Dispositivo / Emulador
1. Asegúrate de tener configurado un dispositivo virtual (AVD) o conectar un teléfono físico con la depuración USB activada.
2. Haz clic en el botón verde **Run (Play)** `▶` en la barra de herramientas superior de Android Studio o presiona `Shift + F10` (Windows/Linux) / `Control + R` (macOS).

---

## 🧪 Ejecutar Pruebas Automatizadas (Tests)

El proyecto incluye pruebas automatizadas (unitarias y de interfaz gráfica mediante Robolectric y Roborazzi). Puedes ejecutarlas directamente desde Android Studio o vía terminal:

```bash
# Ejecutar todas las pruebas unitarias y de simulación de interfaz
gradle :app:testDebugUnitTest
```

---

## 🎨 Visuales y Acabado de la UI

La interfaz de usuario ha sido optimizada para un ajuste ergonómico excepcional:
* **Tema Unificado**: Estilo Material Design 3 con bordes suaves, sombras leves de elevación y esquemas de color de alto contraste.
* **Compactación Inteligente**: Dimensiones ajustadas dinámicamente (`60dp` para la imagen del producto y márgenes balanceados) para garantizar que toda la lista comercial sea legible y quepa completamente en pantallas móviles de tamaño estándar, sin truncar u ocultar elementos críticos de navegación.
* **Acento Pixel-Art**: Ilustraciones detalladas que le otorgan personalidad y un carácter único al aplicativo.

---
⭐ *Proyecto desarrollado para la materia de Computación Móvil, UNEMI 2026.*
