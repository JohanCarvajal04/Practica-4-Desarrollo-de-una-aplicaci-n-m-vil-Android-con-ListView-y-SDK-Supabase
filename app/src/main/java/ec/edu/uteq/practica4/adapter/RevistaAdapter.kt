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
import ec.edu.uteq.practica4.model.Revista
import ec.edu.uteq.practica4.util.Formato
import ec.edu.uteq.practica4.util.abrirEnlace

/**
 * Adaptador personalizado para la lista de revistas (item_revista.xml):
 * portada a la izquierda y datos de la edición a la derecha.
 */
class RevistaAdapter(
    private val context: Context,
    private val revistas: List<Revista>
) : BaseAdapter() {

    private val inflater = LayoutInflater.from(context)

    override fun getCount(): Int = revistas.size
    override fun getItem(position: Int): Revista = revistas[position]
    override fun getItemId(position: Int): Long = revistas[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: inflater.inflate(R.layout.item_revista, parent, false).also {
            it.tag = ViewHolder(it)
        }
        val holder = vista.tag as ViewHolder
        val revista = getItem(position)

        holder.titulo.text = revista.titulo ?: "Revista Mensual UTEQ"
        holder.mes.text = context.getString(R.string.formato_mes, Formato.mes(revista.mes))
        holder.anio.text = context.getString(R.string.formato_anio, revista.anio?.toString() ?: "—")

        Glide.with(context)
            .load(revista.imagen)
            .placeholder(R.drawable.bg_imagen_placeholder)
            .error(R.drawable.bg_imagen_placeholder)
            .centerCrop()
            .into(holder.portada)

        // El enlace de la revista es un PDF: lo abre el navegador o el visor de PDF
        holder.btnVer.setOnClickListener { context.abrirEnlace(revista.url) }

        return vista
    }

    private class ViewHolder(v: View) {
        val portada: ImageView = v.findViewById(R.id.imgPortada)
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val mes: TextView = v.findViewById(R.id.txtMes)
        val anio: TextView = v.findViewById(R.id.txtAnio)
        val btnVer: View = v.findViewById(R.id.btnVer)
    }
}
