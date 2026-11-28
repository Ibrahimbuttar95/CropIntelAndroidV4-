package com.cropintel.v4.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose navigate

@Composable
fun BottomNavigation(
    navController: NavController,
    lang: String,
    onLanguageToggle: () -> Unit
) {
    TabNavigation(
        modifier = Modifier.fillMaxWidth(),
        backgroundColor = Color(0xFF162719),
        indicatorColor = Color(0xFF1B5E20),
        containerColor = Color.Transparent
    ) {
        // Home tab
        Tab(
            icon = {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = null,
                    tint = if (navController.currentDestination?.route == Screen.Home.route) Color(0xFFE8F5E8) else Color(0xFF9DB89F)
                )
            },
            label = {
                Text(
                    text = if (lang == "en") "Home" else "Home",
                    color = if (navController.currentDestination?.route == Screen.Home.route) Color(0xFFE8F5E8) else Color(0xFF9DB89F)
                )
            },
            onClick = {
                navController.navigate(Screen.Home.route) { NavOptions.popUpTo(Screen.Home.route) }
            }
        ) {
            // Favorite content - placeholders for now
        }

        // Crops tab
        Tab(
            icon = {
                Icon(
                    imageVector = Icons.Default.Folder,
                    contentDescription = null,
                    tint = if (navController.currentDestination?.route == Screen.Crops.route) Color(0xFFE8F5E8) else Color(0xFF9DB89F)
                )
            },
            label = {
                Text(
                    text = if (lang == "en") "Crops" else "فصل",
                    color = if (navController.currentDestination?.route == Screen.Crops.route) Color(0xFFE8F5E8) else Color(0xFF9DB89F)
                )
            },
            onClick = {
                navController.navigate(Screen.Crops.route) { NavOptions.popUpTo(Screen.Home.route) }
            }
        ) {
            // Favorite content - placeholders for now
        }

        // Soil tab
        Tab(
            icon = {
                Icon(
                    imageVector = Icons.Default.Leaf,
                    contentDescription = null,
                    tint = if (navController.currentDestination?.route == Screen.Soil.route) Color(0xFFE8F5E8) else Color(0xFF9DB89F)
                )
            },
            label = {
                Text(
                    text = if (lang == "en") "Soil" else "مٹی",
                    color = if (navController.currentDestination?.route == Screen.Soil.route) Color(0xFFE8F5E8) else Color(0xFF9DB89F)
                )
            },
            onClick = {
                navController.navigate(Screen.Soil.route) { NavOptions.popUpTo(Screen.Home.route) }
            }
        ) {
            // Favorite content - placeholders for now
        }

        // Diagnostic tab
        Tab(
            icon = {
                Icon(
                    imageVector = Icons.Default.Error,
                    contentDescription = null,
                    tint = if (navController.currentDestination?.route == Screen.Diagnostic.route) Color(0xFFE8F5E8) else Color(0xFF9DB89F)
                )
            },
            label = {
                Text(
                    text = if (lang == "en") "Diagnostic" else "تشخیص",
                    color = if (navController.currentDestination?.route == Screen.Diagnostic.route) Color(0xFFE8F5E8) else Color(0xFF9DB89F)
                )
            },
            onClick = {
                navController.navigate(Screen.Diagnostic.route) { NavOptions.popUpTo(Screen.Home.route) }
            }
        ) {
            // Favorite content - placeholders for now
        }

        // Irrigation tab
        Tab(
            icon = {
                Icon(
                    imageVector = Icons.Default.Water,
                    contentDescription = null,
                    tint = if (navController.currentDestination?.route == Screen.Irrigation.route) Color(0xFFE8F5E8) else Color(0xFF9DB89F)
                )
            },
            label = {
                Text(
                    text = if (lang == "en") "Irrigation" else "آبپاشی",
                    color = if (navController.currentDestination?.route == Screen.Irrigation.route) Color(0xFFE8F5E8) else Color(0xFF9DB89F)
                )
            },
            onClick = {
                navController.navigate(Screen.Irrigation.route) { NavOptions.popUpTo(Screen.Home.route) }
            }
        ) {
            // Favorite content - placeholders for now
        }

        // Fertilizers tab
        Tab(
            icon = {
                Icon(
                    imageVector = Icons.Default.TrendingUp,
                    contentDescription = null,
                    tint = if (navController.currentDestination?.route == Screen.Fertilizers.route) Color(0xFFE8F5E8) else Color(0xFF9DB89F)
                )
            },
            label = {
                Text(
                    text = if (lang == "en") "Fertilizers" else "کھاد",
                    color = if (navController.currentDestination?.route == Screen.Fertilizers.route) Color(0xFFE8F5E8) else Color(0xFF9DB89F)
                )
            },
            onClick = {
                navController.navigate(Screen.Fertilizers.route) { NavOptions.popUpTo(Screen.Home.route) }
            }
        ) {
            // Favorite content - placeholders for now
        }

        // Market tab
        Tab(
            icon = {
                Icon(
                    imageVector = Icons.Default.Store,
                    contentDescription = null,
                    tint = if (navController.currentDestination?.route == Screen.Market.route) Color(0xFFE8F5E8) else Color(0xFF9DB89F)
                )
            },
            label = {
                Text(
                    text = if (lang == "en") "Market" else "منڈی",
                    color = if (navController.currentDestination?.route == Screen.Market.route) Color(0xFFE8F5E8) else Color(0xFF9DB89F)
                )
            },
            onClick = {
                navController.navigate(Screen.Market.route) { NavOptions.popUpTo(Screen.Home.route) }
            }
        ) {
            // Favorite content - placeholders for now
        }
    }
}