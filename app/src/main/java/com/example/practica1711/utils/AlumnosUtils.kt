package com.example.practica1711.utils

import com.example.practica1711.data.SupabaseManager
import com.example.practica1711.models.Alumno
import com.example.practica1711.models.Materia
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order

/**
 * Consultas y funciones de ayuda para la pantalla de alumnos.
 */
object AlumnosUtils {

    /** Todos los alumnos ordenados alfabéticamente (SELECT * FROM alumnos ORDER BY nombres). */
    suspend fun obtenerAlumnos(): List<Alumno> {
        return SupabaseManager.client
            .from("alumnos")
            .select {
                order("nombres", Order.ASCENDING)
            }
            .decodeList<Alumno>()
    }

    /**
     * Materias de un semestre:
     *   SELECT * FROM materias WHERE nivel = :nivel ORDER BY nombre
     */
    suspend fun obtenerMateriasPorNivel(nivel: Int): List<Materia> {
        return SupabaseManager.client
            .from("materias")
            .select {
                filter { eq("nivel", nivel) }
                order("nombre", Order.ASCENDING)
            }
            .decodeList<Materia>()
    }

    /** "ALAVA ALVARADO JEAN PIERRE" -> "AA" (se muestra cuando el alumno no tiene foto). */
    fun obtenerIniciales(nombres: String): String {
        return nombres.trim()
            .split(" ")
            .filter { it.isNotBlank() }
            .take(2)
            .joinToString("") { it.first().uppercase() }
    }
}
