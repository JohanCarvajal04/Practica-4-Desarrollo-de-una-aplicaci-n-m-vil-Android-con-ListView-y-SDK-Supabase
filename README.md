# Práctica 4: App Android con ListView y SDK de Supabase

Continuación del proyecto `Practica1711` de la Práctica 3. Es una aplicación nativa Android en
Kotlin que consulta en **Supabase** las noticias, los videos de resúmenes semanales y las
revistas mensuales de la **Universidad Técnica Estatal de Quevedo**, y los muestra en `ListView`
con adaptadores personalizados.

| Pantalla | Activity | Tabla | Contenido |
|---|---|---|---|
| Noticias (inicio) | `NoticiasActivity` | `noticias` | Últimas 10: categoría, titular, portada, fecha y enlace |
| Videos | `VideosYoutubeActivity` | `videos_youtube` | Últimos 10: título, portada, fecha y enlace a YouTube |
| Revistas | `RevistasActivity` | `revistas` | Últimas 10: portada a la izquierda; título, mes, año y enlace al PDF |
| Más | `MainActivity` | `alumnos` | Lista de alumnos (Práctica 3) |

📘 **Explicación del desarrollo paso a paso:** [GUIA_PASO_A_PASO.md](GUIA_PASO_A_PASO.md)

## Tecnologías

- Kotlin · Android Studio · AGP 9.5 · minSdk 26 / targetSdk 37
- supabase-kt 3.6 (Postgrest) + Ktor · kotlinx.serialization · corrutinas
- `ListView` + `BaseAdapter` con patrón ViewHolder
- Glide (imágenes) · Shimmer (carga) · Intents (enlaces externos)

## Estructura

```
app/src/main/java/com/example/practica1711/
├── data/       SupabaseManager
├── models/     Alumno, Noticia, VideoYoutube, Revista
├── utils/      NoticiasUtils, VideosYoutubeUtils, RevistasUtils, IntentUtils,
│               NavegacionUtils, SupabaseErrorHandler
├── adapters/   NoticiasAdapter, VideosYoutubeAdapter, RevistasAdapter
├── NoticiasActivity.kt · VideosYoutubeActivity.kt · RevistasActivity.kt
└── MainActivity.kt   (Práctica 3)
supabase/       scripts SQL (tablas + datos)
```

## Cómo ejecutarlo

1. En el *SQL Editor* de Supabase ejecuta en orden los scripts de [`supabase/`](supabase/) (01 a 05; el 05 crea la tabla `materias` para la pantalla de alumnos).
2. Agrega a `local.properties` (ver [`local.properties.example`](local.properties.example)):
   `SUPABASE_URL=...` y `SUPABASE_KEY=...` (clave anon/publishable).
3. Abre el proyecto en Android Studio, sincroniza Gradle y pulsa **Run ▶**.

## Capturas

| Noticias | Videos | Revistas |
|---|---|---|
| ![Noticias](docs/capturas/noticias.png) | ![Videos](docs/capturas/videos.png) | ![Revistas](docs/capturas/revistas.png) |
