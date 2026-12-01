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
import com.example.practica1711.models.Alumno
import com.example.practica1711.utils.AlumnosUtils

/**
 * Adaptador personalizado del ListView de alumnos (diseño item_alumno.xml).
 */
class AlumnoAdapter(
    private val context: Context,
    private val alumnos: List<Alumno>
) : BaseAdapter() {

    override fun getCount(): Int = alumnos.size
    override fun getItem(position: Int): Alumno = alumnos[position]
    override fun getItemId(position: Int): Long = alumnos[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_alumno, parent, false)
            holder = ViewHolder(view)
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        val alumno = getItem(position)

        holder.txtNombre.text = alumno.nombres
        holder.txtCorreo.text = alumno.correo ?: "Correo sin registrar"
        holder.txtTelefono.text = alumno.telefono ?: "Teléfono sin registrar"
        holder.txtIniciales.text = AlumnosUtils.obtenerIniciales(alumno.nombres)

        if (alumno.foto.isNullOrBlank()) {
            // Sin foto: se ven las iniciales. clear() evita que quede la foto de una fila reciclada
            Glide.with(context).clear(holder.imgFoto)
            holder.imgFoto.visibility = View.GONE
        } else {
            // Con foto: Glide la descarga y la muestra encima de las iniciales
            holder.imgFoto.visibility = View.VISIBLE
            Glide.with(context)
                .load(alumno.foto)
                .centerCrop()
                .into(holder.imgFoto)
        }

        return view
    }

    private class ViewHolder(view: View) {
        val txtIniciales: TextView = view.findViewById(R.id.txtIniciales)
        val imgFoto: ImageView = view.findViewById(R.id.imgFoto)
        val txtNombre: TextView = view.findViewById(R.id.txtNombre)
        val txtCorreo: TextView = view.findViewById(R.id.txtCorreo)
        val txtTelefono: TextView = view.findViewById(R.id.txtTelefono)
    }
}
