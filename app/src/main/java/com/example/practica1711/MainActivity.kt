package com.example.practica1711

import android.os.Bundle
import android.view.View
import android.widget.ListView
import android.widget.SimpleAdapter
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.practica1711.data.SupabaseManager
import com.example.practica1711.models.Alumno
import com.example.practica1711.models.Materia
import com.example.practica1711.utils.NavegacionUtils
import com.example.practica1711.utils.SupabaseErrorHandler
import com.facebook.shimmer.ShimmerFrameLayout
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.launch

/**
 * Tema 6: UI, Spinner y ListView con Supabase.
 *  - Selector de nivel (datos locales: R.array.niveles con app:simpleItems).
 *  - Selector de materias (datos remotos: tabla "materias" filtrada por nivel, con setSimpleItems()).
 *  - ListView de alumnos con SimpleAdapter (fila de tres líneas item_alumno.xml),
 *    encabezado (ly_header.xml) y evento de selección.
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Pestañas para volver a Noticias, Videos y Revistas (Práctica 4)
        NavegacionUtils.configurarPestanas(this, NavegacionUtils.Pestana.MAS)

        // Paso 4: capturar la selección del nivel.
        // position empieza en 0 y el nivel en la BD empieza en 1, por eso position + 1
        val listaNiveles = findViewById<MaterialAutoCompleteTextView>(R.id.listaNiveles)
        listaNiveles.setOnItemClickListener { _, _, position, _ ->
            cargarMaterias(position + 1)
        }

        // Paso 11: encabezado del ListView (se agrega ANTES de cargar los alumnos)
        val lvAlumnos = findViewById<ListView>(R.id.lvAlumnos)
        val header = layoutInflater.inflate(R.layout.ly_header, lvAlumnos, false)
        lvAlumnos.addHeaderView(header, null, false)

        // Paso 11: evento de selección. getItemAtPosition() devuelve el mapa de la fila
        // (ya descuenta el encabezado), por eso se puede leer la clave "nombres"
        lvAlumnos.setOnItemClickListener { parent, _, position, _ ->
            val alumno = parent.getItemAtPosition(position) as? Map<*, *>
                ?: return@setOnItemClickListener
            Toast.makeText(this, "Item seleccionado: ${alumno["nombres"]}", Toast.LENGTH_SHORT).show()
        }

        cargarAlumnos()
    }

    /** Paso 7 / 9.1: consulta filtrada por el parámetro nivel. */
    private fun cargarMaterias(nivel: Int) {
        lifecycleScope.launch {
            val selector = findViewById<MaterialAutoCompleteTextView>(R.id.listaMaterias)
            selector.setText("")
            selector.setSimpleItems(emptyArray<String>())
            try {
                // SELECT * FROM materias WHERE nivel = :nivel ORDER BY nombre
                val materias = SupabaseManager.client.from("materias")
                    .select {
                        filter { eq("nivel", nivel) }
                        order("nombre", Order.ASCENDING)
                    }
                    .decodeList<Materia>()

                // map() obtiene los nombres y toTypedArray() los convierte en el arreglo
                // que necesita setSimpleItems() (no hace falta ArrayAdapter explícito)
                selector.setSimpleItems(
                    materias.map { it.nombre.orEmpty() }.toTypedArray()
                )
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@MainActivity, e)
            }
        }
    }

    /** Paso 10 / 12.2: cargar alumnos con SimpleAdapter. */
    private fun cargarAlumnos() {
        val shimmer = findViewById<ShimmerFrameLayout>(R.id.shimmerFrameLayout)
        val lvAlumnos = findViewById<ListView>(R.id.lvAlumnos)
        val txtTotal = findViewById<TextView>(R.id.txtTotalAlumnos)

        shimmer.visibility = View.VISIBLE
        shimmer.startShimmer()
        lvAlumnos.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val alumnos = SupabaseManager.client.from("alumnos")
                    .select { order("nombres", Order.ASCENDING) }
                    .decodeList<Alumno>()

                // Cada alumno se convierte en un mapa: clave -> valor.
                // "id" se conserva en el mapa aunque no se muestre en la fila.
                val datos = alumnos.map {
                    mapOf(
                        "id" to it.id,
                        "nombres" to it.nombres.orEmpty(),
                        "correo" to it.correo.orEmpty(),
                        "telefono" to it.telefono.orEmpty(),
                        "iniciales" to obtenerIniciales(it.nombres.orEmpty())
                    )
                }

                // SimpleAdapter vincula cada CLAVE del mapa (from) con el ID de un TextView (to)
                // de la fila item_alumno.xml. Él mismo crea y reutiliza las filas.
                lvAlumnos.adapter = SimpleAdapter(
                    this@MainActivity, datos, R.layout.item_alumno,
                    arrayOf("nombres", "correo", "telefono", "iniciales"),
                    intArrayOf(R.id.txtNombre, R.id.txtCorreo, R.id.txtTelefono, R.id.txtIniciales)
                )

                txtTotal.text = resources.getQuantityString(R.plurals.total_alumnos, alumnos.size, alumnos.size)
                lvAlumnos.visibility = View.VISIBLE
            } catch (e: Exception) {
                txtTotal.text = getString(R.string.sin_alumnos)
                SupabaseErrorHandler.show(this@MainActivity, e)
            } finally {
                shimmer.stopShimmer()
                shimmer.visibility = View.GONE
            }
        }
    }

    /** "ALAVA ALVARADO JEAN PIERRE" -> "AA" (texto del círculo de cada fila). */
    private fun obtenerIniciales(nombres: String): String {
        return nombres.trim().split(" ")
            .filter { it.isNotBlank() }
            .take(2)
            .joinToString("") { it.first().uppercase() }
    }
}
