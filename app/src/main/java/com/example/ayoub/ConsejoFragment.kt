package com.example.ayoub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment


// Mantengo el constructor vacio porque Android lo invoca por reflexion al rotar la pantalla
class ConsejoFragment : Fragment() {

    private var heroe: String = ""
    private var linaje: String = ""
    private var mensaje: String = ""

    companion object {
        private const val ARG_HEROE = "arg_heroe"
        private const val ARG_LINAJE = "arg_linaje"
        private const val ARG_MENSAJE = "arg_mensaje"

        // Encapsulo los datos en un Bundle para que sobrevivan a la destruccion del fragmento
        fun newInstance(heroe: String, linaje: String, mensaje: String): ConsejoFragment {
            val fragment = ConsejoFragment()
            val args = Bundle()
            args.putString(ARG_HEROE, heroe)
            args.putString(ARG_LINAJE, linaje)
            args.putString(ARG_MENSAJE, mensaje)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Recupero los argumentos de forma segura antes de inflar la interfaz
        arguments?.let { bundle ->
            heroe = bundle.getString(ARG_HEROE) ?: "Desconocido"
            linaje = bundle.getString(ARG_LINAJE) ?: "Sin linaje"
            mensaje = bundle.getString(ARG_MENSAJE) ?: ""
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // En onCreateView solo inflo el XML; las vistas se rellenan cuando ya existen
        return inflater.inflate(R.layout.fragment_consejo, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvHeroe = view.findViewById<TextView>(R.id.tvHeroe)
        val tvLinaje = view.findViewById<TextView>(R.id.tvLinaje)
        val tvMensaje = view.findViewById<TextView>(R.id.tvMensaje)

        tvHeroe.text = heroe
        tvLinaje.text = linaje
        tvMensaje.text = mensaje
    }

    fun obtenerNombreHeroe(): String {
        return heroe
    }
}