package ec.edu.uteq.practica4.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import ec.edu.uteq.practica4.R
import ec.edu.uteq.practica4.model.Noticia
import ec.edu.uteq.practica4.util.Formato
import ec.edu.uteq.practica4.util.abrirEnlace

/**
 * Adaptador personalizado: transforma cada [Noticia] en una fila (item_noticia.xml)
 * del ListView.
 *
 * El ListView le pregunta al adaptador:
 *  - getCount()  -> ¿cuántas filas hay?
 *  - getItem()   -> ¿qué dato va en la fila N?
 *  - getView()   -> dame la vista ya rellenada de la fila N.
 */
class NoticiaAdapter(
    private val context: Context,
    private val noticias: List<Noticia>
) : BaseAdapter() {

    private val inflater = LayoutInflater.from(context)

    override fun getCount(): Int = noticias.size
    override fun getItem(position: Int): Noticia = noticias[position]
    override fun getItemId(position: Int): Long = noticias[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        // Patrón ViewHolder: si Android nos entrega una fila reciclada (convertView)
        // la reutilizamos en lugar de inflar el XML otra vez -> scroll más fluido.
        val vista: View
        val holder: ViewHolder
        if (convertView == null) {
            vista = inflater.inflate(R.layout.item_noticia, parent, false)
            holder = ViewHolder(vista)
            vista.tag = holder
        } else {
            vista = convertView
            holder = convertView.tag as ViewHolder
        }

        val noticia = getItem(position)

        holder.categoria.text = noticia.categoria ?: "General"
        holder.titulo.text = noticia.titulo?.trim()
        holder.fecha.text = Formato.fecha(noticia.fechaPublicacion)
        holder.enlace.text = noticia.url

        // Glide descarga la imagen en segundo plano, la guarda en caché y la coloca en el ImageView
        Glide.with(context)
            .load(noticia.imagen)
            .placeholder(R.drawable.bg_imagen_placeholder)
            .error(R.drawable.bg_imagen_placeholder)
            .centerCrop()
            .into(holder.portada)

        // Al tocar el enlace se abre la noticia completa en el navegador
        holder.btnLeer.setOnClickListener { context.abrirEnlace(noticia.url) }

        return vista
    }

    /** Guarda las referencias a las vistas de una fila para no buscarlas con findViewById cada vez. */
    private class ViewHolder(v: View) {
        val categoria: TextView = v.findViewById(R.id.txtCategoria)
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val portada: ImageView = v.findViewById(R.id.imgPortada)
        val fecha: TextView = v.findViewById(R.id.txtFecha)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
        val btnLeer: View = v.findViewById(R.id.btnLeer)
    }
}
