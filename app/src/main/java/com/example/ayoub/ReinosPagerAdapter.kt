package com.example.ayoub

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

// Paso el Fragment contenedor al constructor para vincular el adaptador a su childFragmentManager
class ReinosPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {

    override fun getItemCount(): Int {
        return 3
    }

    override fun createFragment(position: Int): Fragment {
        val fragmentoReino = when (position) {
            0 -> ReinoDetalleFragment.newInstance(
                "Gondor",
                "Capital: Minas Tirith (La Ciudad Blanca)",
                "El gran reino de los hombres del sur, custodio de las fronteras frente a Mordor " +
                        "y hogar del Árbol Blanco en lo alto de sus siete niveles amurallados."
            )
            1 -> ReinoDetalleFragment.newInstance(
                "Rohan",
                "Capital: Edoras (Castillo Dorado de Meduseld)",
                "La tierra de los Señores de los Caballos, famosa por sus vastas llanuras verdes " +
                        "y por su caballería ligera que acude cuando se encienden las almenaras."
            )
            else -> ReinoDetalleFragment.newInstance(
                "Rivendell",
                "Refugio: Imladris (La Última Morada)",
                "Valle oculto al pie de las Montañas Nubladas gobernado por Elrond, santuario de " +
                        "sabiduría élfica donde se forjó la alianza de la Comunidad del Anillo."
            )
        }
        return fragmentoReino
    }
}