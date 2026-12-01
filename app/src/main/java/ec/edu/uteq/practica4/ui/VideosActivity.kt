package ec.edu.uteq.practica4.ui

import android.widget.BaseAdapter
import ec.edu.uteq.practica4.R
import ec.edu.uteq.practica4.adapter.VideoAdapter
import ec.edu.uteq.practica4.data.UteqRepository
import ec.edu.uteq.practica4.model.Video

/** Pantalla 2: últimos 10 videos de resúmenes semanales (tabla "videos_youtube"). */
class VideosActivity : BaseListaActivity<Video>() {

    override val titulo = R.string.titulo_videos
    override val opcionMenu = R.id.nav_videos

    override suspend fun cargarDatos(): List<Video> = UteqRepository.obtenerVideos()

    override fun crearAdapter(datos: List<Video>): BaseAdapter = VideoAdapter(this, datos)
}
