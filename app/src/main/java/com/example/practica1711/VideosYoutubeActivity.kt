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
import com.example.practica1711.adapters.VideosYoutubeAdapter
import com.example.practica1711.utils.NavegacionUtils
import com.example.practica1711.utils.SupabaseErrorHandler
import com.example.practica1711.utils.VideosYoutubeUtils
import com.facebook.shimmer.ShimmerFrameLayout
import kotlinx.coroutines.launch

/**
 * Pantalla 2: últimos 10 videos de resúmenes semanales de la UTEQ.
 * Tabla de Supabase: videos_youtube
 */
class VideosYoutubeActivity : AppCompatActivity() {

    private lateinit var listViewVideos: ListView
    private lateinit var shimmerVideos: ShimmerFrameLayout
    private lateinit var txtSinVideos: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_videos_youtube)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainVideos)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        listViewVideos = findViewById(R.id.listViewVideos)
        shimmerVideos = findViewById(R.id.shimmerVideos)
        txtSinVideos = findViewById(R.id.txtSinVideos)

        NavegacionUtils.configurarPestanas(this, NavegacionUtils.Pestana.VIDEOS)
        consultarVideos()
    }

    private fun consultarVideos() {
        shimmerVideos.visibility = View.VISIBLE
        shimmerVideos.startShimmer()
        listViewVideos.visibility = View.GONE
        txtSinVideos.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val videos = VideosYoutubeUtils.obtenerUltimosVideos()

                if (videos.isEmpty()) {
                    txtSinVideos.visibility = View.VISIBLE
                } else {
                    listViewVideos.adapter = VideosYoutubeAdapter(this@VideosYoutubeActivity, videos)
                    listViewVideos.visibility = View.VISIBLE
                }
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@VideosYoutubeActivity, e)
            } finally {
                shimmerVideos.stopShimmer()
                shimmerVideos.visibility = View.GONE
            }
        }
    }
}
