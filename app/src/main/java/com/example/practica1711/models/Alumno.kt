package com.example.practica1711.models

import kotlinx.serialization.Serializable

// Paso 9: modelo Alumno (fila de la tabla "alumnos")
@Serializable
data class Alumno(
    val id: Long,
    val nombres: String? = null,
    val correo: String? = null,
    val telefono: String? = null,
    val paralelo: String? = null,
    val foto: String? = null
)
