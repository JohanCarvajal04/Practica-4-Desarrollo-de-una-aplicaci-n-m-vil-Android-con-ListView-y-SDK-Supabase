package ec.edu.uteq.practica4.ui

import android.widget.BaseAdapter
import ec.edu.uteq.practica4.R
import ec.edu.uteq.practica4.adapter.NoticiaAdapter
import ec.edu.uteq.practica4.data.UteqRepository
import ec.edu.uteq.practica4.model.Noticia

/** Pantalla 1: últimas 10 noticias institucionales (tabla "noticias"). */
class NoticiasActivity : BaseListaActivity<Noticia>() {

    override val titulo = R.string.titulo_noticias
    override val opcionMenu = R.id.nav_noticias

    override suspend fun cargarDatos(): List<Noticia> = UteqRepository.obtenerNoticias()

    override fun crearAdapter(datos: List<Noticia>): BaseAdapter = NoticiaAdapter(this, datos)
}
