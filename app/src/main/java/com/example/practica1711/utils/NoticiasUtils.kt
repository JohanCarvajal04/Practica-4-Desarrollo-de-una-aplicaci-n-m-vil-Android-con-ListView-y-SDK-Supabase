package com.example.practica1711.utils

import com.example.practica1711.data.SupabaseManager
import com.example.practica1711.models.Noticia
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

/**
 * Consultas y funciones de ayuda para la pantalla de Noticias.
 */
object NoticiasUtils {

    /**
     * Consulta las últimas 10 noticias de la tabla "noticias",
     * ordenadas de la más reciente a la más antigua.
     *
     * Equivale en SQL a:
     *   SELECT id, titulo, categoria, fecha_publicacion, url, imagen
     *   FROM noticias ORDER BY fecha_publicacion DESC LIMIT 10;
     */
    suspend fun obtenerUltimasNoticias(): List<Noticia> {
        return SupabaseManager.client
            .from("noticias")
            .select(Columns.list("id", "titulo", "categoria", "fecha_publicacion", "url", "imagen")) {
                order("fecha_publicacion", Order.DESCENDING)
                limit(10)
            }
            .decodeList<Noticia>()
    }

    /**
     * Convierte la fecha que llega de Supabase ("2026-08-06") a un texto
     * más legible ("6 de agosto de 2026"). Se reutiliza también en Videos.
     */
    fun formatearFecha(fecha: String?): String {
        if (fecha.isNullOrBlank()) return "Sin fecha"
        return try {
            val formato = DateTimeFormatter.ofPattern("d 'de' MMMM 'de' yyyy", Locale.forLanguageTag("es-EC"))
            LocalDate.parse(fecha).format(formato)
        } catch (e: Exception) {
            fecha // si la fecha viene mal escrita, se muestra tal cual
        }
    }
}
