# Práctica 4 — App Android con ListView y SDK de Supabase

**UTEQ Informa**: aplicación nativa Android (Kotlin) que consulta en **Supabase** la información
institucional de la Universidad Técnica Estatal de Quevedo y la muestra en `ListView` con
adaptadores personalizados.

| Pantalla | Tabla | Contenido |
|---|---|---|
| Noticias | `noticias` | Últimas 10 noticias (categoría, titular, portada, fecha, enlace) |
| Videos | `videos_youtube` | Últimos 10 resúmenes semanales (título, portada, fecha, enlace a YouTube) |
| Revistas | `revistas` | Últimas 10 ediciones (portada a la izquierda; título, año, mes, enlace al PDF) |

📘 **Explicación completa del desarrollo, paso a paso:** [GUIA_PASO_A_PASO.md](GUIA_PASO_A_PASO.md)

## Tecnologías

- Kotlin · Android Studio · minSdk 26 / targetSdk 37
- [supabase-kt](https://github.com/supabase-community/supabase-kt) 3.6 (Postgrest) + Ktor
- `ListView` + `BaseAdapter` con patrón ViewHolder
- [Glide](https://github.com/bumptech/glide) para imágenes
- Intents implícitos para abrir noticias, videos y revistas
- Corrutinas (`lifecycleScope`) y kotlinx.serialization

## Cómo ejecutarlo

1. **Base de datos**: en el *SQL Editor* de tu proyecto Supabase ejecuta, en orden, los scripts de
   [`supabase/`](supabase/):
   `01_uteq_tablas.sql` → `02_..._noticias` → `03_..._videos_youtube` → `04_..._revistas`.
2. **Credenciales**: copia [`local.properties.example`](local.properties.example) como
   `local.properties` y completa `SUPABASE_URL` y `SUPABASE_KEY` (clave *anon/publishable*).
3. Abre el proyecto en Android Studio, sincroniza Gradle y pulsa **Run ▶**.

## Estructura

```
app/src/main/java/ec/edu/uteq/practica4/
├── data/      SupabaseProvider (cliente), UteqRepository (consultas)
├── model/     Noticia, Video, Revista (@Serializable)
├── adapter/   NoticiaAdapter, VideoAdapter, RevistaAdapter (BaseAdapter)
├── ui/        BaseListaActivity + NoticiasActivity, VideosActivity, RevistasActivity
└── util/      Enlaces (Intent), Formato (fechas)
supabase/      scripts SQL (tablas + datos)
```

## Capturas

| Noticias | Videos | Revistas |
|---|---|---|
| ![Noticias](docs/capturas/noticias.png) | ![Videos](docs/capturas/videos.png) | ![Revistas](docs/capturas/revistas.png) |
