package com.example.ayoub

import androidx.appcompat.app.AppCompatActivity
import android.content.Context
import android.os.Bundle
import android.widget.Button

class ConsejoActivity : AppCompatActivity() {

    companion object {
        private const val PREFS_CONSEJO = "ConsejoPrefs"
        private const val KEY_ULTIMO_HEROE = "ultimo_heroe"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_consejo)

        val btnGandalf = findViewById<Button>(R.id.btnGandalf)
        val btnAragorn = findViewById<Button>(R.id.btnAragorn)
        val btnLegolas = findViewById<Button>(R.id.btnLegolas)

        // Protejo la carga inicial con savedInstanceState == null para no duplicar fragmentos al girar
        if (savedInstanceState == null) {
            val prefs = getSharedPreferences(PREFS_CONSEJO, Context.MODE_PRIVATE)
            val heroeGuardado = prefs.getString(KEY_ULTIMO_HEROE, "Gandalf el Gris") ?: "Gandalf el Gris"
            cargarConsejo(heroeGuardado, guardarEnHistorial = false)
        }

        btnGandalf.setOnClickListener {
            cargarConsejo("Gandalf el Gris", guardarEnHistorial = true)
        }

        btnAragorn.setOnClickListener {
            cargarConsejo("Aragorn", guardarEnHistorial = true)
        }

        btnLegolas.setOnClickListener {
            cargarConsejo("Legolas", guardarEnHistorial = true)
        }
    }

    override fun onPause() {
        super.onPause()
        // Leo el heroe del fragmento visible por si el usuario retrocedio con el boton Atras
        val fragmentoActual = supportFragmentManager.findFragmentById(R.id.contenedorConsejo)
        if (fragmentoActual is ConsejoFragment) {
            val prefs = getSharedPreferences(PREFS_CONSEJO, Context.MODE_PRIVATE)
            // Uso apply() para guardar en disco de forma asincrona sin bloquear el hilo principal
            prefs.edit().putString(KEY_ULTIMO_HEROE, fragmentoActual.obtenerNombreHeroe()).apply()
        }
    }

    private fun cargarConsejo(nombreHeroe: String, guardarEnHistorial: Boolean) {
        val (heroe, linaje, mensaje) = obtenerDatosHeroe(nombreHeroe)
        val fragmento = ConsejoFragment.newInstance(heroe, linaje, mensaje)

        val transaccion = supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.contenedorConsejo, fragmento)

        // Omito addToBackStack en la primera carga para no dejar una pantalla vacia al retroceder
        if (guardarEnHistorial) {
            transaccion.addToBackStack(null)
        }

        transaccion.commit()
    }

    private fun obtenerDatosHeroe(nombre: String): Triple<String, String, String> {
        val datos = when (nombre) {
            "Aragorn" -> Triple(
                "Aragorn",
                "Heredero de Isildur",
                "Si con mi vida o mi muerte puedo protegerte, lo haré. Cuenta con mi espada."
            )
            "Legolas" -> Triple(
                "Legolas",
                "Reino del Bosque Negro",
                "Las sombras crecen en el Este; los elfos marcharán junto a los hombres."
            )
            else -> Triple(
                "Gandalf el Gris",
                "Istari (Orden de los Magos)",
                "El Anillo Único debe ser destruido en las grietas del Monte del Destino."
            )
        }
        return datos
    }
}