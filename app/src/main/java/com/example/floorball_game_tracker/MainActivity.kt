package com.example.floorball_game_tracker

import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import androidx.appcompat.widget.Toolbar
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.core.view.MenuProvider
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import timber.log.Timber

class MainActivity : AppCompatActivity() {
    private lateinit var drawerLayout: DrawerLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Timber.i("onCreate")

        setContentView(R.layout.activity_main)

        addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.overflow_menu, menu)
            }

            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                return when (menuItem.itemId) {
                    R.id.aboutFragment -> {
                        NavigationUI.onNavDestinationSelected(
                            menuItem, findNavController(R.id.navHostFragment),
                        )
                    }
                    R.id.setLanguageEn -> {
                        val appLocale: LocaleListCompat = LocaleListCompat.forLanguageTags("en")
                        // Call this on the main thread as it may require Activity.restart()
                        AppCompatDelegate.setApplicationLocales(appLocale)
                        true // true omdat we dit wel afhandelen
                    }
                    R.id.setLanguageFr -> {
                        val appLocale: LocaleListCompat = LocaleListCompat.forLanguageTags("fr")
                        // Call this on the main thread as it may require Activity.restart()
                        AppCompatDelegate.setApplicationLocales(appLocale)
                        true // true omdat we dit wel afhandelen
                    }
                    else -> false
                }
            }
        })
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        // ActionBar koppelen aan de Navigation Controller
        val navController = this.findNavController(R.id.navHostFragment)
        NavigationUI.setupActionBarWithNavController(this, navController)

        // DrawerLayout koppelen aan de Navigation Controller
        drawerLayout = findViewById(R.id.drawerLayout)
        val appBarConfiguration = AppBarConfiguration(navController.graph, drawerLayout)
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration)

        // Material View object toevoegen aan Navigation Controller
        var navView = findViewById<NavigationView>(R.id.navView)
        NavigationUI.setupWithNavController(navView, navController)

        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        NavigationUI.setupWithNavController(bottomNavigation, navController)
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = this.findNavController(R.id.navHostFragment)
        return NavigationUI.navigateUp(navController, drawerLayout)
    }
}
