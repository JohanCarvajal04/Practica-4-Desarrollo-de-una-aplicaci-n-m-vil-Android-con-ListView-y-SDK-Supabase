package com.example.practica1711

import android.os.Bundle
import android.view.View
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.practica1711.adapters.NoticiasAdapter
import com.example.practica1711.utils.NavegacionUtils
import com.example.practica1711.utils.NoticiasUtils
import com.example.practica1711.utils.SupabaseErrorHandler
import com.facebook.shimmer.ShimmerFrameLayout
import kotlinx.coroutines.launch

/**
 * Pantalla 1 (inicio de la app): últimas 10 noticias institucionales.
 * Tabla de Supabase: noticias
 */
class NoticiasActivity : AppCompatActivity() {

    private lateinit var listViewNoticias: ListView
    private lateinit var shimmerNoticias: ShimmerFrameLayout
    private lateinit var txtSinNoticias: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_noticias)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainNoticias)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        listViewNoticias = findViewById(R.id.listViewNoticias)
        shimmerNoticias = findViewById(R.id.shimmerNoticias)
        txtSinNoticias = findViewById(R.id.txtSinNoticias)

        NavegacionUtils.configurarPestanas(this, NavegacionUtils.Pestana.NOTICIAS)
        consultarNoticias()
    }

    private fun consultarNoticias() {
        // Mientras se consulta: se muestra el esqueleto animado y se ocultan la lista y el mensaje
        shimmerNoticias.visibility = View.VISIBLE
        shimmerNoticias.startShimmer()
        listViewNoticias.visibility = View.GONE
        txtSinNoticias.visibility = View.GONE

        // La consulta a Supabase se hace en una corrutina para no congelar la pantalla
        lifecycleScope.launch {
            try {
                val noticias = NoticiasUtils.obtenerUltimasNoticias()

                if (noticias.isEmpty()) {
                    txtSinNoticias.visibility = View.VISIBLE
                } else {
                    // Se entrega la lista al adaptador personalizado y este llena el ListView
                    listViewNoticias.adapter = NoticiasAdapter(this@NoticiasActivity, noticias)
                    listViewNoticias.visibility = View.VISIBLE
                }
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@NoticiasActivity, e)
            } finally {
                shimmerNoticias.stopShimmer()
                shimmerNoticias.visibility = View.GONE
            }
        }
    }
}
