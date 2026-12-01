package com.example.practica1711.utils

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.core.net.toUri
import com.example.practica1711.R

/**
 * Abre enlaces externos (noticia, video o revista) mediante un Intent implícito.
 */
object IntentUtils {

    /**
     * ACTION_VIEW le dice a Android "quiero ver esta URL"; el sistema elige la app:
     *  - página web  -> navegador
     *  - YouTube     -> app de YouTube (si está instalada) o navegador
     *  - PDF         -> navegador o visor de PDF
     */
    fun abrirEnlace(context: Context, url: String?) {
        if (url.isNullOrBlank()) {
            Toast.makeText(context, R.string.enlace_no_disponible, Toast.LENGTH_SHORT).show()
            return
        }
        val intent = Intent(Intent.ACTION_VIEW, url.trim().toUri())
        try {
            context.startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            // No hay ninguna app instalada que pueda abrir el enlace
            Toast.makeText(context, R.string.sin_app_para_enlace, Toast.LENGTH_SHORT).show()
        }
    }
}
