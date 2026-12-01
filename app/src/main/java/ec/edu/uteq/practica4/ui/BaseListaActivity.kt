package ec.edu.uteq.practica4.ui

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.BaseAdapter
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.annotation.IdRes
import androidx.annotation.StringRes
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.lifecycle.lifecycleScope
import com.google.android.material.bottomnavigation.BottomNavigationView
import ec.edu.uteq.practica4.R
import ec.edu.uteq.practica4.data.SupabaseProvider
import io.github.jan.supabase.exceptions.HttpRequestException
import io.github.jan.supabase.exceptions.RestException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

/**
 * Clase base que comparten las 3 pantallas (Noticias, Videos y Revistas).
 *
 * Todas hacen lo mismo:
 *   1. Mostrar el encabezado con el título de la pantalla.
 *   2. Consultar Supabase en una corrutina mientras se ve un ProgressBar.
 *   3. Entregar los datos a un adaptador personalizado del ListView.
 *   4. Mostrar un mensaje + botón "Reintentar" si algo falla.
 *   5. Navegar entre pantallas con la barra inferior.
 *
 * Cada pantalla hija solo indica QUÉ datos cargar y QUÉ adaptador usar.
 * <T> es el tipo de dato de la lista (Noticia, Video o Revista).
 */
abstract class BaseListaActivity<T> : AppCompatActivity() {

    /** Texto que aparece en el encabezado verde. */
    @get:StringRes
    protected abstract val titulo: Int

    /** Opción de la barra inferior que corresponde a esta pantalla. */
    @get:IdRes
    protected abstract val opcionMenu: Int

    /** Consulta a Supabase (la implementa cada pantalla usando UteqRepository). */
    protected abstract suspend fun cargarDatos(): List<T>

    /** Crea el adaptador personalizado con los datos obtenidos. */
    protected abstract fun crearAdapter(datos: List<T>): BaseAdapter

    private lateinit var lista: ListView
    private lateinit var progreso: ProgressBar
    private lateinit var contenedorMensaje: View
    private lateinit var txtMensaje: TextView
    private lateinit var navegacion: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Dibuja la app de borde a borde; iconos de la barra de estado en blanco sobre el verde
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT))
        setContentView(R.layout.activity_lista)

        lista = findViewById(R.id.lista)
        progreso = findViewById(R.id.progreso)
        contenedorMensaje = findViewById(R.id.contenedorMensaje)
        txtMensaje = findViewById(R.id.txtMensaje)
        navegacion = findViewById(R.id.navegacion)

        findViewById<TextView>(R.id.txtTituloPantalla).setText(titulo)
        findViewById<View>(R.id.btnReintentar).setOnClickListener { cargar() }

        ajustarBordesDePantalla()
        configurarNavegacion()
        cargar()
    }

    override fun onResume() {
        super.onResume()
        // Al volver a esta pantalla, marcamos su opción en la barra inferior
        navegacion.menu.findItem(opcionMenu).isChecked = true
    }

    /** Con edge-to-edge la app dibuja detrás de la barra de estado: el encabezado se separa de ella. */
    private fun ajustarBordesDePantalla() {
        val encabezado = findViewById<View>(R.id.encabezado)
        val paddingOriginal = encabezado.paddingTop
        ViewCompat.setOnApplyWindowInsetsListener(encabezado) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.updatePadding(top = paddingOriginal + barras.top)
            insets
        }
    }

    private fun configurarNavegacion() {
        navegacion.selectedItemId = opcionMenu
        navegacion.setOnItemSelectedListener { item ->
            if (item.itemId == opcionMenu) return@setOnItemSelectedListener true

            val destino = when (item.itemId) {
                R.id.nav_noticias -> NoticiasActivity::class.java
                R.id.nav_videos -> VideosActivity::class.java
                R.id.nav_revistas -> RevistasActivity::class.java
                else -> return@setOnItemSelectedListener false
            }
            // Intent explícito: abre otra Activity de NUESTRA app.
            // REORDER_TO_FRONT reutiliza la pantalla si ya estaba abierta (no vuelve a consultar).
            val intent = Intent(this, destino).addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT)
            startActivity(intent)
            true
        }
    }

    /** Consulta los datos y actualiza la interfaz según el resultado. */
    private fun cargar() {
        if (!SupabaseProvider.estaConfigurado) {
            mostrarMensaje(getString(R.string.error_sin_configuracion))
            return
        }

        mostrarCargando()

        // lifecycleScope: la corrutina se cancela sola si el usuario cierra la pantalla
        lifecycleScope.launch {
            try {
                val datos = cargarDatos()   // <- petición de red a Supabase
                if (datos.isEmpty()) {
                    mostrarMensaje(getString(R.string.lista_vacia))
                } else {
                    lista.adapter = crearAdapter(datos)
                    mostrarLista()
                }
            } catch (e: CancellationException) {
                throw e // la pantalla se cerró: no es un error real
            } catch (e: RestException) {
                // Supabase respondió, pero con error (tabla inexistente, permisos RLS, clave inválida…)
                mostrarMensaje(getString(R.string.error_supabase, e.error))
            } catch (e: HttpRequestException) {
                // No se pudo llegar al servidor (sin Internet, URL mal escrita…)
                mostrarMensaje(getString(R.string.error_conexion))
            } catch (e: Exception) {
                mostrarMensaje(getString(R.string.error_generico, e.message ?: e.javaClass.simpleName))
            }
        }
    }

    private fun mostrarCargando() {
        progreso.visibility = View.VISIBLE
        lista.visibility = View.GONE
        contenedorMensaje.visibility = View.GONE
    }

    private fun mostrarLista() {
        progreso.visibility = View.GONE
        lista.visibility = View.VISIBLE
        contenedorMensaje.visibility = View.GONE
    }

    private fun mostrarMensaje(texto: String) {
        progreso.visibility = View.GONE
        lista.visibility = View.GONE
        contenedorMensaje.visibility = View.VISIBLE
        txtMensaje.text = texto
    }
}
