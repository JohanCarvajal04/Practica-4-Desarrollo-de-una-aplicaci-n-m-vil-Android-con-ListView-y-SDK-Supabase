// Archivo de compilación raíz: solo declara los plugins que usarán los módulos.
// "apply false" significa: descárgalo, pero no lo apliques aquí (se aplica en :app).
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.serialization) apply false
}
