package com.example.practica1711.utils

import com.example.practica1711.data.SupabaseManager
import com.example.practica1711.models.Revista
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order

/**
 * Consultas y funciones de ayuda para la pantalla de Revistas.
 */
object RevistasUtils {

    private val meses = listOf(
        "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
        "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
    )

    /**
     * Consulta las últimas 10 ediciones de la tabla "revistas".
     * Se ordena primero por año y luego por mes, ambos de forma descendente:
     *   ORDER BY anio DESC, mes DESC LIMIT 10
     */
    suspend fun obtenerUltimasRevistas(): List<Revista> {
        return SupabaseManager.client
            .from("revistas")
            .select(Columns.list("id", "titulo", "anio", "mes", "url", "imagen")) {
                order("anio", Order.DESCENDING)
                order("mes", Order.DESCENDING)
                limit(10)
            }
            .decodeList<Revista>()
    }

    /** Convierte el número de mes (1..12) en su nombre: 9 -> "Septiembre". */
    fun nombreMes(mes: Int?): String {
        return if (mes != null && mes in 1..12) meses[mes - 1] else "Mes desconocido"
    }
}
