import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    // Genera el código para convertir JSON <-> data class (@Serializable)
    alias(libs.plugins.kotlin.serialization)
}

// ---------------------------------------------------------------------------
// Leemos las credenciales de Supabase desde local.properties (archivo que NO
// se sube a GitHub) para no dejar la URL y la clave escritas en el código.
// ---------------------------------------------------------------------------
val localProperties = Properties().apply {
    val archivo = rootProject.file("local.properties")
    if (archivo.exists()) archivo.inputStream().use { load(it) }
}

android {
    namespace = "ec.edu.uteq.practica4"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "ec.edu.uteq.practica4"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        // Quedan disponibles en Kotlin como BuildConfig.SUPABASE_URL / SUPABASE_KEY
        buildConfigField("String", "SUPABASE_URL", "\"${localProperties.getProperty("SUPABASE_URL", "")}\"")
        buildConfigField("String", "SUPABASE_KEY", "\"${localProperties.getProperty("SUPABASE_KEY", "")}\"")
    }

    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    // AndroidX + Material Design
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.lifecycle.runtime.ktx) // lifecycleScope (corrutinas)
    implementation(libs.material)

    // Supabase (PostgREST = consultas a las tablas) + motor HTTP Ktor
    implementation(platform(libs.supabase.bom))
    implementation(libs.supabase.postgrest)
    implementation(libs.ktor.client.android)

    // Glide para cargar imágenes desde URL
    implementation(libs.glide)

    testImplementation(libs.junit)
}
