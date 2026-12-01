package ec.edu.uteq.practica4.data

import ec.edu.uteq.practica4.BuildConfig
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

/**
 * Punto único de acceso al SDK de Supabase.
 *
 * Es un "object" (singleton): el cliente se crea UNA sola vez, la primera vez
 * que alguien lo usa (by lazy), y se reutiliza en toda la app.
 */
object SupabaseProvider {

    /** true si local.properties tiene SUPABASE_URL y SUPABASE_KEY. */
    val estaConfigurado: Boolean
        get() = BuildConfig.SUPABASE_URL.isNotBlank() && BuildConfig.SUPABASE_KEY.isNotBlank()

    val client: SupabaseClient by lazy {
        createSupabaseClient(
            supabaseUrl = BuildConfig.SUPABASE_URL,
            supabaseKey = BuildConfig.SUPABASE_KEY
        ) {
            // Postgrest es el módulo que permite hacer SELECT sobre las tablas
            install(Postgrest)
        }
    }
}
