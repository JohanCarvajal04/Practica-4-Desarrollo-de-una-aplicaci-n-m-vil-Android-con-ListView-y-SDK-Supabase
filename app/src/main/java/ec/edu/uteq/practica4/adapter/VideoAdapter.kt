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
import ec.edu.uteq.practica4.model.Video
import ec.edu.uteq.practica4.util.Formato
import ec.edu.uteq.practica4.util.abrirEnlace

/** Adaptador personalizado para la lista de videos (item_video.xml). */
class VideoAdapter(
    private val context: Context,
    private val videos: List<Video>
) : BaseAdapter() {

    private val inflater = LayoutInflater.from(context)

    override fun getCount(): Int = videos.size
    override fun getItem(position: Int): Video = videos[position]
    override fun getItemId(position: Int): Long = videos[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        // Misma idea del ViewHolder que en NoticiaAdapter, escrita de forma más corta
        val vista = convertView ?: inflater.inflate(R.layout.item_video, parent, false).also {
            it.tag = ViewHolder(it)
        }
        val holder = vista.tag as ViewHolder
        val video = getItem(position)

        holder.titulo.text = video.titulo?.trim()
        holder.fecha.text = Formato.fecha(video.fechaPublicacion)
        holder.enlace.text = video.url

        Glide.with(context)
            .load(video.imagen)
            .placeholder(R.drawable.bg_imagen_placeholder)
            .error(R.drawable.bg_imagen_placeholder)
            .centerCrop()
            .into(holder.portada)

        // Tanto la portada como el enlace abren el video (app de YouTube o navegador)
        val abrir = View.OnClickListener { context.abrirEnlace(video.url) }
        holder.contenedorPortada.setOnClickListener(abrir)
        holder.btnReproducir.setOnClickListener(abrir)

        return vista
    }

    private class ViewHolder(v: View) {
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val portada: ImageView = v.findViewById(R.id.imgPortada)
        val contenedorPortada: View = v.findViewById(R.id.contenedorPortada)
        val fecha: TextView = v.findViewById(R.id.txtFecha)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
        val btnReproducir: View = v.findViewById(R.id.btnReproducir)
    }
}
