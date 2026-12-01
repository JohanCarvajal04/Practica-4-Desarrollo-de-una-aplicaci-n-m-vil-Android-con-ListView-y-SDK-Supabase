package com.example.practica1711.models

import kotlinx.serialization.Serializable

// Una fila de la tabla "revistas" de Supabase. "url" es el enlace al PDF de la edición.
@Serializable
data class Revista(
    val id: Long,
    val titulo: String? = null,
    val anio: Int? = null,
    val mes: Int? = null,
    val url: String? = null,
    val imagen: String? = null
)
