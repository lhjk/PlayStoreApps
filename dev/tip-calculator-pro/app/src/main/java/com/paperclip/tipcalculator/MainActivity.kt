package com.paperclip.tipcalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.paperclip.tipcalculator.ui.screens.CalculatorScreen
import com.paperclip.tipcalculator.ui.screens.SettingsScreen
import com.paperclip.tipcalculator.ui.screens.TippingGuideScreen
import com.paperclip.tipcalculator.ui.theme.TipCalculatorTheme
import com.paperclip.tipcalculator.viewmodel.CalculatorViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TipCalculatorTheme {
                TipCalculatorApp()
            }
        }
    }
}

sealed class Screen(val route: String, val labelResId: Int) {
    data object Calculator : Screen("calculator", R.string.nav_calculator)
    data object TippingGuide : Screen("tipping_guide", R.string.nav_tipping_guide)
    data object Settings : Screen("settings", R.string.nav_settings)
}

@Composable
fun TipCalculatorApp() {
    val navController = rememberNavController()
    val calculatorViewModel: CalculatorViewModel = viewModel()
    
    val items = listOf(Screen.Calculator, Screen.TippingGuide, Screen.Settings)
    
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                
                items.forEach { screen ->
                    val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
                    
                    NavigationBarItem(
                        icon = {
                            when (screen) {
                                Screen.Calculator -> Icon(
                                    Icons.Filled.Calculate,
                                    contentDescription = null
                                )
                                Screen.TippingGuide -> Icon(
                                    Icons.Outlined.Language,
                                    contentDescription = null
                                )
                                Screen.Settings -> Icon(
                                    Icons.Filled.Settings,
                                    contentDescription = null
                                )
                            }
                        },
                        label = { Text(stringResource(screen.labelResId)) },
                        selected = selected,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Calculator.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Calculator.route) {
                CalculatorScreen(viewModel = calculatorViewModel)
            }
            composable(Screen.TippingGuide.route) {
                TippingGuideScreen()
            }
            composable(Screen.Settings.route) {
                SettingsScreen(viewModel = calculatorViewModel)
            }
        }
    }
}