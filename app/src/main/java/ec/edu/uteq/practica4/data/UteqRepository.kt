package ec.edu.uteq.practica4.data

import ec.edu.uteq.practica4.model.Noticia
import ec.edu.uteq.practica4.model.Revista
import ec.edu.uteq.practica4.model.Video
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order

/**
 * Repositorio: concentra TODAS las consultas a Supabase.
 * Las Activities no saben cómo se obtienen los datos, solo llaman a estas funciones.
 *
 * Las funciones son "suspend" porque hacen una petición de red: se ejecutan
 * dentro de una corrutina y no bloquean la interfaz gráfica.
 */
object UteqRepository {

    private const val LIMITE = 10L
    private val db get() = SupabaseProvider.client

    /** Últimas 10 noticias, de la más reciente a la más antigua. */
    suspend fun obtenerNoticias(): List<Noticia> =
        db.from("noticias")
            .select(columns = Columns.list("id", "titulo", "categoria", "fecha_publicacion", "url", "imagen")) {
                order("fecha_publicacion", Order.DESCENDING)
                limit(LIMITE)
            }
            .decodeList<Noticia>()

    /** Últimos 10 videos de resúmenes semanales, del más reciente al más antiguo. */
    suspend fun obtenerVideos(): List<Video> =
        db.from("videos_youtube")
            .select(columns = Columns.list("id", "titulo", "fecha_publicacion", "url", "imagen")) {
                order("fecha_publicacion", Order.DESCENDING)
                limit(LIMITE)
            }
            .decodeList<Video>()

    /** Últimas 10 revistas: primero por año y luego por mes, ambos descendentes. */
    suspend fun obtenerRevistas(): List<Revista> =
        db.from("revistas")
            .select(columns = Columns.list("id", "titulo", "anio", "mes", "url", "imagen")) {
                order("anio", Order.DESCENDING)
                order("mes", Order.DESCENDING)
                limit(LIMITE)
            }
            .decodeList<Revista>()
}
