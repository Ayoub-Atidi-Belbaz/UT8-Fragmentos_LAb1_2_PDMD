package com.example.ayoub

import android.content.Context
import android.os.Bundle
import android.view.MenuItem
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView


class AtlasActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var toolbar: MaterialToolbar
    private lateinit var navigationView: NavigationView
    private var idSeccionActual: Int = R.id.nav_reinos

    companion object {
        private const val PREFS_ATLAS = "AtlasPrefs"
        private const val KEY_SECCION = "seccion_activa"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_atlas)

        drawerLayout = findViewById(R.id.drawerLayout)
        toolbar = findViewById(R.id.toolbarAtlas)
        navigationView = findViewById(R.id.navigationView)

        setSupportActionBar(toolbar)

        // Sincronizo el icono hamburguesa de la barra superior con la apertura del cajon lateral
        val toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.abrir_menu,
            R.string.cerrar_menu
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        navigationView.setNavigationItemSelectedListener(this)

        // Intercepto el boton Atras para cerrar primero el menu lateral si esta desplegado
        val callbackAtras = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START)
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        }
        onBackPressedDispatcher.addCallback(this, callbackAtras)

        if (savedInstanceState == null) {
            val prefs = getSharedPreferences(PREFS_ATLAS, Context.MODE_PRIVATE)
            idSeccionActual = prefs.getInt(KEY_SECCION, R.id.nav_reinos)
            mostrarSeccion(idSeccionActual)
            navigationView.setCheckedItem(idSeccionActual)
        }
    }

    override fun onPause() {
        super.onPause()
        // Guardo la seccion elegida en el menu lateral por si el usuario cierra la app
        val prefs = getSharedPreferences(PREFS_ATLAS, Context.MODE_PRIVATE)
        prefs.edit().putInt(KEY_SECCION, idSeccionActual).apply()
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        mostrarSeccion(item.itemId)
        drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }

    private fun mostrarSeccion(itemId: Int) {
        idSeccionActual = itemId
        if (itemId == R.id.nav_mordor) {
            toolbar.title = "Mapa de Mordor"
            supportFragmentManager.beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.contenedorAtlas, MordorFragment())
                .commit()
        } else {
            toolbar.title = "Reinos Libres"
            supportFragmentManager.beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.contenedorAtlas, ReinosLibresFragment())
                .commit()
        }
    }
}


