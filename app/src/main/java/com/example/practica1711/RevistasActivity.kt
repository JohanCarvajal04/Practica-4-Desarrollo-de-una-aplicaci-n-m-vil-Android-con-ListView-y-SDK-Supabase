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
import com.example.practica1711.adapters.RevistasAdapter
import com.example.practica1711.utils.NavegacionUtils
import com.example.practica1711.utils.RevistasUtils
import com.example.practica1711.utils.SupabaseErrorHandler
import com.facebook.shimmer.ShimmerFrameLayout
import kotlinx.coroutines.launch

/**
 * Pantalla 3: últimas 10 ediciones de la Revista Mensual UTEQ.
 * Tabla de Supabase: revistas
 */
class RevistasActivity : AppCompatActivity() {

    private lateinit var listViewRevistas: ListView
    private lateinit var shimmerRevistas: ShimmerFrameLayout
    private lateinit var txtSinRevistas: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_revistas)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainRevistas)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        listViewRevistas = findViewById(R.id.listViewRevistas)
        shimmerRevistas = findViewById(R.id.shimmerRevistas)
        txtSinRevistas = findViewById(R.id.txtSinRevistas)

        NavegacionUtils.configurarPestanas(this, NavegacionUtils.Pestana.REVISTAS)
        consultarRevistas()
    }

    private fun consultarRevistas() {
        shimmerRevistas.visibility = View.VISIBLE
        shimmerRevistas.startShimmer()
        listViewRevistas.visibility = View.GONE
        txtSinRevistas.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val revistas = RevistasUtils.obtenerUltimasRevistas()

                if (revistas.isEmpty()) {
                    txtSinRevistas.visibility = View.VISIBLE
                } else {
                    listViewRevistas.adapter = RevistasAdapter(this@RevistasActivity, revistas)
                    listViewRevistas.visibility = View.VISIBLE
                }
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@RevistasActivity, e)
            } finally {
                shimmerRevistas.stopShimmer()
                shimmerRevistas.visibility = View.GONE
            }
        }
    }
}
