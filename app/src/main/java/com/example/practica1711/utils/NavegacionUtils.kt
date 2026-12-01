package com.example.practica1711.utils

import android.app.Activity
import android.content.Intent
import android.graphics.Typeface
import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.example.practica1711.MainActivity
import com.example.practica1711.NoticiasActivity
import com.example.practica1711.R
import com.example.practica1711.RevistasActivity
import com.example.practica1711.VideosYoutubeActivity

/**
 * Maneja la barra de pestañas superior (Noticias | Videos | Revistas | Más)
 * que se incluye en las tres pantallas con <include layout="@layout/ly_pestanas" />.
 */
object NavegacionUtils {

    enum class Pestana { NOTICIAS, VIDEOS, REVISTAS, MAS }

    fun configurarPestanas(activity: Activity, actual: Pestana) {
        // 1. Resaltar la pestaña de la pantalla actual (texto verde en negrita + indicador)
        val (idTexto, idIndicador) = when (actual) {
            Pestana.NOTICIAS -> R.id.txtTabNoticias to R.id.indTabNoticias
            Pestana.VIDEOS -> R.id.txtTabVideos to R.id.indTabVideos
            Pestana.REVISTAS -> R.id.txtTabRevistas to R.id.indTabRevistas
            Pestana.MAS -> R.id.txtTabMas to R.id.indTabMas
        }
        activity.findViewById<TextView>(idTexto).apply {
            setTextColor(ContextCompat.getColor(activity, R.color.uteq_verde))
            setTypeface(typeface, Typeface.BOLD)
        }
        activity.findViewById<View>(idIndicador).visibility = View.VISIBLE

        // 2. Al tocar otra pestaña, abrir su pantalla con un Intent explícito
        abrirAlTocar(activity, R.id.btnTabNoticias, NoticiasActivity::class.java, actual != Pestana.NOTICIAS)
        abrirAlTocar(activity, R.id.btnTabVideos, VideosYoutubeActivity::class.java, actual != Pestana.VIDEOS)
        abrirAlTocar(activity, R.id.btnTabRevistas, RevistasActivity::class.java, actual != Pestana.REVISTAS)
        abrirAlTocar(activity, R.id.btnTabMas, MainActivity::class.java, actual != Pestana.MAS) // alumnos
    }

    private fun abrirAlTocar(activity: Activity, idBoton: Int, destino: Class<*>, habilitado: Boolean) {
        activity.findViewById<View>(idBoton).setOnClickListener {
            if (!habilitado) return@setOnClickListener // ya estamos en esa pantalla
            val intent = Intent(activity, destino)
            // Si la pantalla ya estaba abierta, se trae al frente en lugar de crear otra
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            activity.startActivity(intent)
        }
    }
}
