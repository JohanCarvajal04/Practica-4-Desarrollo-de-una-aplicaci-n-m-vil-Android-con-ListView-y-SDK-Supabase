package ec.edu.uteq.practica4.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** Representa una fila de la tabla "videos_youtube". */
@Serializable
data class Video(
    val id: Long,
    val titulo: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    val url: String? = null,
    val imagen: String? = null
)
