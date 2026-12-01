package ec.edu.uteq.practica4.util

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

/** Funciones de ayuda para mostrar fechas y meses en español. */
object Formato {

    private val locale = Locale.forLanguageTag("es-EC")
    private val formatoFecha = DateTimeFormatter.ofPattern("d 'de' MMMM 'de' yyyy", locale)

    private val meses = listOf(
        "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
        "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
    )

    /** "2026-08-06" -> "6 de agosto de 2026". Si no se puede convertir, devuelve el texto original. */
    fun fecha(fechaIso: String?): String {
        if (fechaIso.isNullOrBlank()) return "Sin fecha"
        return try {
            LocalDate.parse(fechaIso).format(formatoFecha)
        } catch (e: Exception) {
            fechaIso
        }
    }

    /** 9 -> "Septiembre". */
    fun mes(numero: Int?): String =
        if (numero != null && numero in 1..12) meses[numero - 1] else "—"
}
