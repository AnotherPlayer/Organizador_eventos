package com.example.organizador_eventos

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.organizador_eventos.databinding.ActivityMainBinding

/**
 * Actividad principal única que coordina la Toolbar, el Navigation Drawer,
 * la BottomNavigationView y el grafo de navegación XML.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private lateinit var appBarConfiguration: AppBarConfiguration

    // Solo Inicio muestra el botón hamburguesa; el resto de vistas del Drawer regresan con flecha atrás
    private val topLevelDestinations = setOf(
        R.id.nav_home
    )

    private val destinationsWithBottomNav = setOf(
        R.id.nav_home,
        R.id.nav_query,
        R.id.nav_calendar,
        R.id.sheet_day_events,
        R.id.dialog_exit
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.topAppBar)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        appBarConfiguration = AppBarConfiguration(
            topLevelDestinations,
            binding.drawerLayout
        )

        setupActionBarWithNavController(navController, appBarConfiguration)
        setupDrawerNavigation()
        setupBottomNavigation()
        observeDestinationChanges()
        registerBackHandler()
    }

    private fun setupDrawerNavigation() {
        binding.navView.setNavigationItemSelectedListener { menuItem ->
            binding.drawerLayout.closeDrawer(GravityCompat.START)
            if (menuItem.itemId == R.id.dialog_exit) {
                navigateToExitDialog()
                false
            } else {
                NavigationUI.onNavDestinationSelected(menuItem, navController)
            }
        }
    }

    private fun setupBottomNavigation() {
        binding.bottomNav.setOnItemSelectedListener { menuItem ->
            if (menuItem.itemId == R.id.dialog_exit) {
                navigateToExitDialog()
                false
            } else {
                NavigationUI.onNavDestinationSelected(menuItem, navController)
            }
        }
    }

    private fun observeDestinationChanges() {
        navController.addOnDestinationChangedListener { _, destination, _ ->
            val isTopLevel = destination.id in topLevelDestinations
            binding.drawerLayout.setDrawerLockMode(
                if (isTopLevel) DrawerLayout.LOCK_MODE_UNLOCKED else DrawerLayout.LOCK_MODE_LOCKED_CLOSED
            )

            val showBottomBar = destination.id in destinationsWithBottomNav
            binding.bottomNav.visibility = if (showBottomBar) View.VISIBLE else View.GONE

            // Sincroniza visualmente la selección activa cuando se navega desde el Drawer o código
            if (destination.id == R.id.nav_home || destination.id == R.id.nav_query) {
                binding.bottomNav.menu.findItem(destination.id)?.isChecked = true
            }
            if (destination.id == R.id.nav_home) {
                binding.navView.checkedItem?.isChecked = false
            } else {
                binding.navView.setCheckedItem(destination.id)
            }
        }
    }

    private fun navigateToExitDialog() {
        if (navController.currentDestination?.id != R.id.dialog_exit) {
            navController.navigate(R.id.dialog_exit)
        }
    }

    private fun registerBackHandler() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    binding.drawerLayout.closeDrawer(GravityCompat.START)
                } else if (!navController.navigateUp(appBarConfiguration)) {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }
}
