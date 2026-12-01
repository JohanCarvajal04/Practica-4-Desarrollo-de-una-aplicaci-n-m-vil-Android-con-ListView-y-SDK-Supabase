package ec.edu.uteq.practica4.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Representa una fila de la tabla "noticias".
 * @Serializable permite que el SDK convierta el JSON de Supabase en este objeto.
 * @SerialName indica el nombre real de la columna cuando difiere del nombre en Kotlin.
 */
@Serializable
data class Noticia(
    val id: Long,
    val titulo: String? = null,
    val categoria: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    val url: String? = null,
    val imagen: String? = null
)
