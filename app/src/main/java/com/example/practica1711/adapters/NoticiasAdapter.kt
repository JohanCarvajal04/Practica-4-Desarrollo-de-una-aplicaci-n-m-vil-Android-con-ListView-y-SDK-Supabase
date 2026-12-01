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
import com.example.practica1711.models.Noticia
import com.example.practica1711.utils.IntentUtils
import com.example.practica1711.utils.NoticiasUtils

/**
 * Adaptador personalizado del ListView de noticias.
 * Convierte cada objeto Noticia en una fila con el diseño item_noticia.xml.
 */
class NoticiasAdapter(
    private val context: Context,
    private val noticias: List<Noticia>
) : BaseAdapter() {

    // ¿Cuántas filas tiene la lista?
    override fun getCount(): Int = noticias.size

    // ¿Qué objeto corresponde a la fila "position"?
    override fun getItem(position: Int): Noticia = noticias[position]

    // Identificador único de la fila (usamos el id de la tabla)
    override fun getItemId(position: Int): Long = noticias[position].id

    // Construye (o recicla) la vista de una fila y la llena con los datos
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            // Primera vez: se infla el XML de la fila y se guardan sus vistas en un ViewHolder
            view = LayoutInflater.from(context).inflate(R.layout.item_noticia, parent, false)
            holder = ViewHolder(view)
            view.tag = holder
        } else {
            // Fila reciclada: se reutiliza la vista que salió de la pantalla
            view = convertView
            holder = view.tag as ViewHolder
        }

        val noticia = getItem(position)

        holder.txtCategoria.text = noticia.categoria ?: "General"
        holder.txtTitulo.text = noticia.titulo?.trim()
        holder.txtFecha.text = NoticiasUtils.formatearFecha(noticia.fecha_publicacion)
        holder.txtUrl.text = noticia.url

        // Glide descarga la portada desde Internet y la muestra en el ImageView
        Glide.with(context)
            .load(noticia.imagen)
            .placeholder(R.drawable.bg_placeholder_imagen)
            .error(R.drawable.bg_placeholder_imagen)
            .centerCrop()
            .into(holder.imgPortada)

        // Al tocar el enlace se abre la noticia completa en el navegador
        holder.btnLeerNoticia.setOnClickListener {
            IntentUtils.abrirEnlace(context, noticia.url)
        }

        return view
    }

    // Guarda las referencias de las vistas de una fila para no llamar a findViewById cada vez
    private class ViewHolder(view: View) {
        val txtCategoria: TextView = view.findViewById(R.id.txtCategoria)
        val txtTitulo: TextView = view.findViewById(R.id.txtTitulo)
        val imgPortada: ImageView = view.findViewById(R.id.imgPortada)
        val txtFecha: TextView = view.findViewById(R.id.txtFecha)
        val txtUrl: TextView = view.findViewById(R.id.txtUrl)
        val btnLeerNoticia: View = view.findViewById(R.id.btnLeerNoticia)
    }
}
