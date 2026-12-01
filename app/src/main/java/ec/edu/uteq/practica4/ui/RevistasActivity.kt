package ec.edu.uteq.practica4.ui

import android.widget.BaseAdapter
import ec.edu.uteq.practica4.R
import ec.edu.uteq.practica4.adapter.RevistaAdapter
import ec.edu.uteq.practica4.data.UteqRepository
import ec.edu.uteq.practica4.model.Revista

/** Pantalla 3: últimas 10 ediciones de la Revista Mensual UTEQ (tabla "revistas"). */
class RevistasActivity : BaseListaActivity<Revista>() {

    override val titulo = R.string.titulo_revistas
    override val opcionMenu = R.id.nav_revistas

    override suspend fun cargarDatos(): List<Revista> = UteqRepository.obtenerRevistas()

    override fun crearAdapter(datos: List<Revista>): BaseAdapter = RevistaAdapter(this, datos)
}
