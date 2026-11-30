package com.example.ayoub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class MordorFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_mordor, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvAlertaMordor = view.findViewById<TextView>(R.id.tvAlertaMordor)
        tvAlertaMordor.text = "El Ojo sin Párpado vigila desde la cima de Barad-dûr. " +
                "Las legiones de orcos se concentran frente a la Puerta Negra y el Monte del Destino " +
                "arde bajo cenizas volcánicas. Ningún viajero debe cruzar Gorgoroth sin escolta."
    }
}