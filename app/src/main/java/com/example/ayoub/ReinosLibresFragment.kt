package com.example.ayoub

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class ReinosLibresFragment : Fragment() {

    private lateinit var viewPagerReinos: ViewPager2
    private var tabLayoutMediator: TabLayoutMediator? = null

    companion object {
        private const val PREFS_REINOS = "ReinosPrefs"
        private const val KEY_TAB_ACTIVA = "tab_activa"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_reinos_libres, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tabLayout = view.findViewById<TabLayout>(R.id.tabLayoutReinos)
        viewPagerReinos = view.findViewById(R.id.viewPagerReinos)

        val adaptador = ReinosPagerAdapter(this)
        viewPagerReinos.adapter = adaptador

        val titulosReinos = listOf("Gondor", "Rohan", "Rivendell")

        // Vinculo bidireccionalmente las pestañas con el deslizamiento lateral de ViewPager2
        tabLayoutMediator = TabLayoutMediator(tabLayout, viewPagerReinos) { tab, position ->
            tab.text = titulosReinos[position]
        }
        tabLayoutMediator?.attach()

        // Restauro la ultima pestaña visitada si no venimos de una rotacion gestionada por el sistema
        if (savedInstanceState == null) {
            val prefs = requireContext().getSharedPreferences(PREFS_REINOS, Context.MODE_PRIVATE)
            val tabGuardada = prefs.getInt(KEY_TAB_ACTIVA, 0)
            viewPagerReinos.setCurrentItem(tabGuardada, false)
        }
    }

    override fun onPause() {
        super.onPause()
        // Guardo el indice de la pestaña actual antes de pasar a segundo plano o cerrar la app
        val prefs = requireContext().getSharedPreferences(PREFS_REINOS, Context.MODE_PRIVATE)
        prefs.edit().putInt(KEY_TAB_ACTIVA, viewPagerReinos.currentItem).apply()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // Desvinculo el mediador al destruir la vista del fragmento para evitar fugas de memoria
        tabLayoutMediator?.detach()
        tabLayoutMediator = null
    }
}