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
import com.example.practica1711.models.VideoYoutube
import com.example.practica1711.utils.IntentUtils
import com.example.practica1711.utils.NoticiasUtils

/**
 * Adaptador personalizado del ListView de videos (diseño item_video_youtube.xml).
 */
class VideosYoutubeAdapter(
    private val context: Context,
    private val videos: List<VideoYoutube>
) : BaseAdapter() {

    override fun getCount(): Int = videos.size
    override fun getItem(position: Int): VideoYoutube = videos[position]
    override fun getItemId(position: Int): Long = videos[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_video_youtube, parent, false)
            holder = ViewHolder(view)
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        val video = getItem(position)

        holder.txtTitulo.text = video.titulo?.trim()
        holder.txtFecha.text = NoticiasUtils.formatearFecha(video.fecha_publicacion)
        holder.txtUrl.text = video.url

        Glide.with(context)
            .load(video.imagen)
            .placeholder(R.drawable.bg_placeholder_imagen)
            .error(R.drawable.bg_placeholder_imagen)
            .centerCrop()
            .into(holder.imgPortada)

        // El enunciado pide que se abra el video al tocar el enlace O la portada
        holder.contenedorPortada.setOnClickListener {
            IntentUtils.abrirEnlace(context, video.url)
        }
        holder.btnReproducir.setOnClickListener {
            IntentUtils.abrirEnlace(context, video.url)
        }

        return view
    }

    private class ViewHolder(view: View) {
        val txtTitulo: TextView = view.findViewById(R.id.txtTitulo)
        val contenedorPortada: View = view.findViewById(R.id.contenedorPortada)
        val imgPortada: ImageView = view.findViewById(R.id.imgPortada)
        val txtFecha: TextView = view.findViewById(R.id.txtFecha)
        val txtUrl: TextView = view.findViewById(R.id.txtUrl)
        val btnReproducir: View = view.findViewById(R.id.btnReproducir)
    }
}
