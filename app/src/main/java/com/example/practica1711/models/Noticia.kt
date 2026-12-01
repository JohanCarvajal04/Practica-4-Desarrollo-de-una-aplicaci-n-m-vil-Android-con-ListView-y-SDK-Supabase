package com.example.practica1711.models

import kotlinx.serialization.Serializable

// Una fila de la tabla "noticias" de Supabase.
// Los nombres de las variables son iguales a las columnas (igual que en Alumno.kt).
@Serializable
data class Noticia(
    val id: Long,
    val titulo: String? = null,
    val categoria: String? = null,
    val fecha_publicacion: String? = null,
    val url: String? = null,
    val imagen: String? = null
)
