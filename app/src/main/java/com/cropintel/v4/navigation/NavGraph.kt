package com.cropintel.v4.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.cropintel.v4.R

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Crops : Screen("crops")
    object Soil : Screen("soil")
    object Diagnostic : Screen("diagnostic")
    object Irrigation : Screen("irrigation")
    object Fertilizers : Screen("fertilizers")
    object Market : Screen("market")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    lang: String,
    onLanguageToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController = navController, lang = lang, onLanguageToggle = onLanguageToggle)
        }

        composable(Screen.Crops.route) {
            CropsScreen(navController = navController, lang = lang)
        }

        composable(Screen.Soil.route) {
            SoilScreen(navController = navController, lang = lang)
        }

        composable(Screen.Diagnostic.route) {
            DiagnosticScreen(navController = navController, lang = lang)
        }

        composable(Screen.Irrigation.route) {
            IrrigationScreen(navController = navController, lang = lang)
        }

        composable(Screen.Fertilizers.route) {
            FertilizersScreen(navController = navController, lang = lang)
        }

        composable(Screen.Market.route) {
            MarketScreen(navController = navController, lang = lang)
        }
    }
}