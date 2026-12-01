package com.example.practica1711.models

import kotlinx.serialization.Serializable

// Una fila de la tabla "videos_youtube" de Supabase.
@Serializable
data class VideoYoutube(
    val id: Long,
    val titulo: String? = null,
    val fecha_publicacion: String? = null,
    val url: String? = null,
    val imagen: String? = null
)
