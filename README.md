# Practica-4-Desarrollo-de-una-aplicacion-movil-Android-con-ListView-y-SDK-Supabase
# Noticias, Videos y Revistas UTEQ con ListView y Supabase

**Materia:** Aplicaciones Móviles<br>
**Estudiante:** Johan Stalin Carvajal Loor<br>
**Fecha:** 01/12/2026<br>
**Institución:** Universidad Técnica Estatal de Quevedo

---
## Descripción

Esta aplicación móvil nativa para Android, desarrollada en Kotlin, consulta y muestra información institucional de la Universidad Técnica Estatal de Quevedo almacenada en **Supabase**: las últimas noticias, los videos de resúmenes semanales y las ediciones de la Revista Mensual UTEQ.

El proyecto continúa la Práctica 3 (consulta de alumnos). Cada listado se muestra en un `ListView` con un **adaptador personalizado**. Las imágenes de portada se cargan desde Internet con **Glide** y los enlaces se abren en el navegador o en YouTube mediante **Intents**. La pantalla de alumnos también se rediseñó: ahora tiene desplegables de semestre y materia y una lista con avatar de cada estudiante.

---
## Capturas de Pantalla

### Noticias institucionales
Últimas 10 noticias ordenadas por fecha de publicación (de la más reciente a la más antigua). Cada tarjeta muestra la categoría, el titular, la imagen de portada, la fecha y el enlace para leer la noticia completa.

![Captura de pantalla de noticias](app/src/main/res/drawable/evidencia_noticias.png)

### Resúmenes semanales (videos)
Últimos 10 videos de resúmenes semanales. Al tocar la portada o el enlace se abre el video en YouTube.

![Captura de pantalla de videos](app/src/main/res/drawable/evidencia_videos.webp)

### Revista institucional
Últimas 10 ediciones de la Revista Mensual UTEQ, ordenadas por año y mes. La portada va a la izquierda y la información de la edición a la derecha, con el enlace para ver el PDF.

![Captura de pantalla de revistas](app/src/main/res/drawable/evidencia_revistas.png)

### Alumnos (pestaña "Más")
Lista de alumnos con avatar, correo y teléfono, y consulta de materias por semestre mediante desplegables.

![Captura de pantalla de alumnos](app/src/main/res/drawable/evidencia_alumnos.png)

---
## Características

* **Tres listados institucionales:** noticias (`noticias`), videos (`videos_youtube`) y revistas (`revistas`), cada uno con los 10 registros más recientes obtenidos desde Supabase.
* **ListView con adaptadores personalizados:** cada fila tiene su propio diseño XML (tarjetas con `MaterialCardView`) y se llena con un `BaseAdapter` que aplica el patrón *ViewHolder* para reutilizar las vistas al hacer scroll.
* **Carga de imágenes con Glide:** las portadas se descargan desde Internet con *placeholder* mientras cargan, imagen de respaldo si fallan y caché en memoria y disco.
* **Apertura de enlaces con Intent:** los botones "Leer noticia completa", "Reproducir video en YouTube" y "Ver revista PDF" abren el contenido en la aplicación correspondiente del dispositivo.
* **Navegación por pestañas:** barra superior **Noticias | Videos | Revistas | Más** presente en todas las pantallas, con la pestaña activa resaltada.
* **Pantalla de alumnos (Tema 6: UI, Spinner y ListView):**
  * Selector de nivel con datos locales (`R.array.niveles` mediante `app:simpleItems`).
  * Selector de materias con datos remotos: al elegir un nivel se consulta la tabla `materias` filtrada por `nivel = position + 1` y se carga con `setSimpleItems()`.
  * `ListView` de alumnos con **`SimpleAdapter`** y una fila de tres líneas (nombre, correo y teléfono) más un círculo con las iniciales.
  * Encabezado del `ListView` (`ly_header.xml`, agregado con `addHeaderView`) y evento de selección que muestra un `Toast` con el nombre del alumno.
* **Skeleton Loading:** animación Shimmer mientras se consultan los datos.
* **Control de errores:** diálogos informativos cuando falla la conexión o la consulta.
* **Diseño institucional:** colores verde y dorado de la UTEQ, logo en el encabezado y soporte *Edge-to-Edge*.
* **Credenciales seguras:** la URL y la clave de Supabase se leen desde `local.properties` y no se publican en el repositorio.

---
## Detalles Técnicos

* **Lenguaje y Plataforma:**
  * **Kotlin** como lenguaje principal.
  * **Android SDK:** `compileSdk 37`, `targetSdk 37` y `minSdk 26`.
  * **Android Gradle Plugin 9.5** con soporte de Kotlin integrado.
* **Actividades:**
  * **`NoticiasActivity.kt`:** pantalla de inicio; consulta y muestra las noticias.
  * **`VideosYoutubeActivity.kt`:** consulta y muestra los videos de resúmenes semanales.
  * **`RevistasActivity.kt`:** consulta y muestra las revistas mensuales.
  * **`MainActivity.kt`:** pantalla de alumnos; contiene `cargarMaterias(nivel)` (consulta filtrada) y `cargarAlumnos()` (consulta + `SimpleAdapter`).
* **Modelos (`models/`):** clases `@Serializable` que mapean las tablas de Supabase: `Noticia`, `VideoYoutube`, `Revista`, `Alumno` y `Materia`.
* **Adaptadores:**
  * **Personalizados (`adapters/`):** `NoticiasAdapter`, `VideosYoutubeAdapter` y `RevistasAdapter`, basados en `BaseAdapter` con *ViewHolder*.
  * **Estándar:** `SimpleAdapter` para los alumnos, que vincula las claves de un mapa (`nombres`, `correo`, `telefono`, `iniciales`) con los `TextView` de `item_alumno.xml`.
* **Utilidades (`utils/`):**
  * **`NoticiasUtils`, `VideosYoutubeUtils`, `RevistasUtils`:** consultas a Supabase (`select`, `order`, `limit`) y funciones de formato (fechas en español, nombre del mes).
  * **`IntentUtils`:** abre enlaces externos con `Intent.ACTION_VIEW`.
  * **`NavegacionUtils`:** configura las pestañas y la navegación entre pantallas.
  * **`SupabaseErrorHandler`:** muestra los diálogos de error.
* **Datos (`data/`):** **`SupabaseManager`** es el objeto singleton que crea el cliente de Supabase con el módulo `Postgrest`.
* **Consultas a Supabase:**

  | Pantalla | Tabla | Orden | Límite |
  |---|---|---|---|
  | Noticias | `noticias` | `fecha_publicacion` descendente | 10 |
  | Videos | `videos_youtube` | `fecha_publicacion` descendente | 10 |
  | Revistas | `revistas` | `anio` y `mes` descendentes | 10 |
  | Alumnos | `alumnos` | `nombres` ascendente | — |
  | Materias | `materias` | filtro por `nivel`, `nombre` ascendente | — |

* **Librerías y Dependencias:**
  * **Supabase Postgrest Kotlin 3.6 (`io.github.jan-tennert.supabase`):** cliente para consultar la base de datos.
  * **Ktor Client (`io.ktor:ktor-client-android`):** motor HTTP del SDK de Supabase.
  * **Kotlinx Serialization:** conversión automática de JSON a objetos Kotlin.
  * **Glide 4.16 (`com.github.bumptech.glide`):** carga de imágenes desde URL.
  * **Facebook Shimmer:** animación de carga *Skeleton*.
  * **Material Components:** tarjetas, desplegables, diálogos e imágenes redondeadas.
* **Diseño y Recursos Visuales:**
  * **Layouts de pantalla:** `activity_noticias.xml`, `activity_videos_youtube.xml`, `activity_revistas.xml` y `activity_main.xml`.
  * **Layouts de fila:** `item_noticia.xml`, `item_video_youtube.xml`, `item_revista.xml` y `item_alumno.xml`.
  * **`ly_pestanas.xml`:** barra de pestañas reutilizada con `<include>`.
  * **`ly_header.xml`:** encabezado "Lista de alumnos" del `ListView`.
  * **`item_skeleton_tarjeta.xml` e `item_skeleton_alumno.xml`:** tarjetas del efecto Shimmer.
  * **Drawables:** íconos vectoriales (`ic_uteq_*`), fondos con `<shape>` (`bg_*`), logo `uteq.webp` y capturas de evidencia (`evidencia_*`).
* **Configuración de Seguridad:**
  * **`local.properties`:** guarda `SUPABASE_URL` y `SUPABASE_KEY` de forma privada (incluido en `.gitignore`).
  * **`local.properties.example`:** plantilla pública con las variables necesarias.

---
## Cómo ejecutar el proyecto

1. Clonar el repositorio y abrirlo en Android Studio.
2. Crear el archivo `local.properties` en la raíz (puedes copiar `local.properties.example`) con las credenciales del proyecto de Supabase:
   ```properties
   SUPABASE_URL=https://tu-proyecto.supabase.co
   SUPABASE_KEY=tu-clave-publishable
   ```
3. Sincronizar Gradle (**Sync Project with Gradle Files**).
4. Ejecutar la aplicación en un emulador o dispositivo con conexión a Internet (**Run ▶**).

---
## Estructura del Proyecto

```text
Practica1711/
├── .gitattributes
├── .gitignore
├── README.md
├── build.gradle.kts
├── local.properties.example
├── settings.gradle.kts
└── app/
    ├── build.gradle.kts
    └── src/
        └── main/
            ├── AndroidManifest.xml
            ├── java/
            │   └── com/
            │       └── example/
            │           └── practica1711/
            │               ├── MainActivity.kt
            │               ├── NoticiasActivity.kt
            │               ├── RevistasActivity.kt
            │               ├── VideosYoutubeActivity.kt
            │               ├── adapters/
            │               │   ├── NoticiasAdapter.kt
            │               │   ├── RevistasAdapter.kt
            │               │   └── VideosYoutubeAdapter.kt
            │               ├── data/
            │               │   └── SupabaseManager.kt
            │               ├── models/
            │               │   ├── Alumno.kt
            │               │   ├── Materia.kt
            │               │   ├── Noticia.kt
            │               │   ├── Revista.kt
            │               │   └── VideoYoutube.kt
            │               └── utils/
            │                   ├── IntentUtils.kt
            │                   ├── NavegacionUtils.kt
            │                   ├── NoticiasUtils.kt
            │                   ├── RevistasUtils.kt
            │                   ├── SupabaseErrorHandler.kt
            │                   └── VideosYoutubeUtils.kt
            └── res/
                ├── drawable/
                │   ├── evidencia_alumnos.png
                │   ├── evidencia_noticias.png
                │   ├── evidencia_revistas.png
                │   ├── evidencia_videos.webp
                │   ├── bg_*.xml
                │   ├── ic_uteq_*.xml
                │   └── uteq.webp
                ├── layout/
                │   ├── activity_main.xml
                │   ├── activity_noticias.xml
                │   ├── activity_revistas.xml
                │   ├── activity_videos_youtube.xml
                │   ├── item_alumno.xml
                │   ├── item_noticia.xml
                │   ├── item_revista.xml
                │   ├── item_skeleton_alumno.xml
                │   ├── item_skeleton_tarjeta.xml
                │   ├── item_video_youtube.xml
                │   ├── ly_header.xml
                │   └── ly_pestanas.xml
                └── values/
                    ├── colors.xml
                    ├── strings.xml
                    └── themes.xml
```
