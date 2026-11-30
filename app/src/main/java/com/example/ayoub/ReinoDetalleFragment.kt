package com.example.ayoub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

// Reutilizo este mismo fragmento parametrizado para mostrar cualquiera de los tres reinos
class ReinoDetalleFragment : Fragment() {


    private var nombre: String = ""
    private var capital: String = ""
    private var descripcion: String = ""

    companion object {
        private const val ARG_NOMBRE = "arg_nombre"
        private const val ARG_CAPITAL = "arg_capital"
        private const val ARG_DESCRIPCION = "arg_descripcion"

        fun newInstance(nombre: String, capital: String, descripcion: String): ReinoDetalleFragment {
            val fragment = ReinoDetalleFragment()
            val args = Bundle()
            args.putString(ARG_NOMBRE, nombre)
            args.putString(ARG_CAPITAL, capital)
            args.putString(ARG_DESCRIPCION, descripcion)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let { bundle ->
            nombre = bundle.getString(ARG_NOMBRE) ?: ""
            capital = bundle.getString(ARG_CAPITAL) ?: ""
            descripcion = bundle.getString(ARG_DESCRIPCION) ?: ""
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_reino_detalle, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvNombre = view.findViewById<TextView>(R.id.tvNombreReino)
        val tvCapital = view.findViewById<TextView>(R.id.tvCapitalReino)
        val tvDescripcion = view.findViewById<TextView>(R.id.tvDescripcionReino)

        tvNombre.text = nombre
        tvCapital.text = capital
        tvDescripcion.text = descripcion
    }
}