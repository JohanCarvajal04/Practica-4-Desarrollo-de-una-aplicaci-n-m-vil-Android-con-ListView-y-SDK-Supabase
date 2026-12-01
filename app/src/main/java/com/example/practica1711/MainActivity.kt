package com.example.practica1711

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.practica1711.adapters.AlumnoAdapter
import com.example.practica1711.utils.AlumnosUtils
import com.example.practica1711.utils.NavegacionUtils
import com.example.practica1711.utils.SupabaseErrorHandler
import com.facebook.shimmer.ShimmerFrameLayout
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import kotlinx.coroutines.launch

/**
 * Pantalla de alumnos (Práctica 3, mejorada en la Práctica 4):
 *  - Desplegable de semestre -> carga las materias de ese semestre desde la tabla "materias".
 *  - ListView con adaptador personalizado (AlumnoAdapter) con los alumnos de la tabla "alumnos".
 *  - Pestañas para volver a Noticias, Videos y Revistas.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var listaNiveles: MaterialAutoCompleteTextView
    private lateinit var listaMaterias: MaterialAutoCompleteTextView
    private lateinit var lvAlumnos: ListView
    private lateinit var shimmerFrameLayout: ShimmerFrameLayout
    private lateinit var txtSinAlumnos: TextView
    private lateinit var txtTotalAlumnos: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        listaNiveles = findViewById(R.id.listaNiveles)
        listaMaterias = findViewById(R.id.listaMaterias)
        lvAlumnos = findViewById(R.id.lvAlumnos)
        shimmerFrameLayout = findViewById(R.id.shimmerFrameLayout)
        txtSinAlumnos = findViewById(R.id.txtSinAlumnos)
        txtTotalAlumnos = findViewById(R.id.txtTotalAlumnos)

        NavegacionUtils.configurarPestanas(this, NavegacionUtils.Pestana.MAS)
        configurarDesplegables()
        consultarAlumnos()
    }

    private fun configurarDesplegables() {
        // Semestres: vienen del arreglo R.array.niveles (strings.xml)
        listaNiveles.setSimpleItems(resources.getStringArray(R.array.niveles))

        listaNiveles.setOnItemClickListener { _, _, position, _ ->
            // position empieza en 0, el nivel en la BD empieza en 1
            consultarMaterias(nivel = position + 1)
        }

        listaMaterias.setOnItemClickListener { parent, _, position, _ ->
            val materia = parent.getItemAtPosition(position).toString()
            Toast.makeText(this, "Materia: $materia", Toast.LENGTH_SHORT).show()
        }
    }

    private fun consultarMaterias(nivel: Int) {
        // Limpiar la materia anterior al cambiar de semestre
        listaMaterias.setText("", false)
        listaMaterias.setSimpleItems(emptyArray<String>())

        lifecycleScope.launch {
            try {
                val materias = AlumnosUtils.obtenerMateriasPorNivel(nivel)
                if (materias.isEmpty()) {
                    Toast.makeText(this@MainActivity, "No hay materias para este semestre", Toast.LENGTH_SHORT).show()
                }
                listaMaterias.setSimpleItems(materias.map { it.nombre.orEmpty() }.toTypedArray())
            } catch (e: Exception) {
                if (e.message?.contains("PGRST205") == true) {
                    // PGRST205 = la tabla no existe en Supabase
                    MaterialAlertDialogBuilder(this@MainActivity)
                        .setTitle(R.string.falta_tabla_materias_titulo)
                        .setMessage(R.string.falta_tabla_materias_mensaje)
                        .setPositiveButton("Aceptar", null)
                        .show()
                } else {
                    SupabaseErrorHandler.show(this@MainActivity, e)
                }
            }
        }
    }

    private fun consultarAlumnos() {
        shimmerFrameLayout.visibility = View.VISIBLE
        shimmerFrameLayout.startShimmer()
        lvAlumnos.visibility = View.GONE
        txtSinAlumnos.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val alumnos = AlumnosUtils.obtenerAlumnos()

                txtTotalAlumnos.text = resources.getQuantityString(R.plurals.total_alumnos, alumnos.size, alumnos.size)

                if (alumnos.isEmpty()) {
                    txtSinAlumnos.visibility = View.VISIBLE
                } else {
                    lvAlumnos.adapter = AlumnoAdapter(this@MainActivity, alumnos)
                    lvAlumnos.visibility = View.VISIBLE
                }
            } catch (e: Exception) {
                txtTotalAlumnos.text = getString(R.string.sin_alumnos)
                SupabaseErrorHandler.show(this@MainActivity, e)
            } finally {
                shimmerFrameLayout.stopShimmer()
                shimmerFrameLayout.visibility = View.GONE
            }
        }
    }
}
