package com.example.practica1711.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.example.practica1711.R
import com.example.practica1711.models.Revista
import com.example.practica1711.utils.IntentUtils
import com.example.practica1711.utils.RevistasUtils

/**
 * Adaptador personalizado del ListView de revistas (diseño item_revista.xml):
 * portada a la izquierda y la información a la derecha.
 */
class RevistasAdapter(
    private val context: Context,
    private val revistas: List<Revista>
) : BaseAdapter() {

    override fun getCount(): Int = revistas.size
    override fun getItem(position: Int): Revista = revistas[position]
    override fun getItemId(position: Int): Long = revistas[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_revista, parent, false)
            holder = ViewHolder(view)
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        val revista = getItem(position)
        val anio = revista.anio ?: 0

        holder.txtTitulo.text = revista.titulo ?: "Revista Mensual UTEQ"
        // Ej.: "Octubre 2026"
        holder.txtMes.text = context.getString(R.string.formato_mes_anio, RevistasUtils.nombreMes(revista.mes), anio)
        // Ej.: "Año: 2026"
        holder.txtAnio.text = context.getString(R.string.formato_anio, anio)

        Glide.with(context)
            .load(revista.imagen)
            .placeholder(R.drawable.bg_placeholder_imagen)
            .error(R.drawable.bg_placeholder_imagen)
            .centerCrop()
            .into(holder.imgPortada)

        // El enlace de la revista es un PDF: se abre en el navegador
        holder.btnVerRevista.setOnClickListener {
            IntentUtils.abrirEnlace(context, revista.url)
        }

        return view
    }

    private class ViewHolder(view: View) {
        val imgPortada: ImageView = view.findViewById(R.id.imgPortada)
        val txtTitulo: TextView = view.findViewById(R.id.txtTitulo)
        val txtMes: TextView = view.findViewById(R.id.txtMes)
        val txtAnio: TextView = view.findViewById(R.id.txtAnio)
        val btnVerRevista: View = view.findViewById(R.id.btnVerRevista)
    }
}
