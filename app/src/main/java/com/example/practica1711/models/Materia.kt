package com.example.practica1711.models

import kotlinx.serialization.Serializable

// Una fila de la tabla "materias" (se crea con el script 05_materias.sql).
// nivel = número de semestre (1..8).
@Serializable
data class Materia(
    val id: Long,
    val nombre: String? = null,
    val nivel: Int? = null
)
