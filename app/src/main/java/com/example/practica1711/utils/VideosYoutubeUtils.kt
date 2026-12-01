package com.example.practica1711.utils

import com.example.practica1711.data.SupabaseManager
import com.example.practica1711.models.VideoYoutube
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order

/**
 * Consultas para la pantalla de Videos (resúmenes semanales).
 */
object VideosYoutubeUtils {

    /**
     * Consulta los últimos 10 videos de la tabla "videos_youtube",
     * del más reciente al más antiguo.
     */
    suspend fun obtenerUltimosVideos(): List<VideoYoutube> {
        return SupabaseManager.client
            .from("videos_youtube")
            .select(Columns.list("id", "titulo", "fecha_publicacion", "url", "imagen")) {
                order("fecha_publicacion", Order.DESCENDING)
                limit(10)
            }
            .decodeList<VideoYoutube>()
    }
}
