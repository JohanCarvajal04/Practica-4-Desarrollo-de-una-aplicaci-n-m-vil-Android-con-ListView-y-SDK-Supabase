package ec.edu.uteq.practica4.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.core.net.toUri
import ec.edu.uteq.practica4.R

/**
 * Abre un enlace externo con un Intent implícito (ACTION_VIEW).
 *
 * Android busca qué app puede abrir esa URL: el navegador para una noticia o
 * un PDF, y la app de YouTube (si está instalada) para un video.
 */
fun Context.abrirEnlace(url: String?) {
    if (url.isNullOrBlank()) {
        Toast.makeText(this, R.string.enlace_no_disponible, Toast.LENGTH_SHORT).show()
        return
    }
    val intent = Intent(Intent.ACTION_VIEW, url.trim().toUri())
    try {
        startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(this, R.string.sin_app_para_enlace, Toast.LENGTH_SHORT).show()
    }
}
