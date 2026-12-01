package ec.edu.uteq.practica4.model

import kotlinx.serialization.Serializable

/** Representa una fila de la tabla "revistas". "url" apunta al PDF de la edición. */
@Serializable
data class Revista(
    val id: Long,
    val titulo: String? = null,
    val anio: Int? = null,
    val mes: Int? = null,
    val url: String? = null,
    val imagen: String? = null
)
