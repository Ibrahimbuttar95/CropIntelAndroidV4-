package com.cropintel.v4.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavOptions
import androidx.navigation.compose.navigate
import com.cropintel.v4.theme.CropIntelTheme

@Composable
fun MarketScreen(navController: NavHostController, lang: String) {
    // Sample mandi rate data - in production would come from API/network
    var wheatRate by remember { mutableStateOf("2150") }
    var riceRate by remember { mutableStateOf("1800") }
    var cottonRate by remember { mutableStateOf("4800") }
    var soybeanRate by remember { mutableStateOf("3200") }
    var maizeRate by remember { mutableStateOf("1650") }

    CropIntelTheme {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = if (lang == "ur") "منڈی کے ریٹ" else "Mandi Rates",
                    style = MaterialTheme.typography.h5,
                    color = Color(0xFFE8F5E8)
                )

                Text(
                    text = if (lang == "ur") "Current market rates for major crops" else "Current market rates for major crops in your region",
                    color = Color(0xFF9DB89F),
                    modifier = Modifier.padding(top = 8.dp)
                )

                Column(
                    modifier = Modifier.padding(top = 24.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    // Wheat rate
                    OutlinedTextField(
                        value = wheatRate,
                        onValueChange = { wheatRate = it },
                        label = {
                            Text(text = if (lang == "en") "Wheat (per maund)" else "Wheat (per maund)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Wheat,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    // Rice rate
                    OutlinedTextField(
                        value = riceRate,
                        onValueChange = { riceRate = it },
                        label = {
                            Text(text = if (lang == "en") "Rice (per maund)" else "Rice (per maund)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Rice,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    // Cotton rate
                    OutlinedTextField(
                        value = cottonRate,
                        onValueChange = { cottonRate = it },
                        label = {
                            Text(text = if (lang == "en") "Cotton (per kg)" else "Cotton (per kg)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Store,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    // Soybean rate
                    OutlinedTextField(
                        value = soybeanRate,
                        onValueChange = { soybeanRate = it },
                        label = {
                            Text(text = if (lang == "en") "Soybean (per maund)" else "Soybean (per maund)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Beans,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    // Maize rate
                    OutlinedTextField(
                        value = maizeRate,
                        onValueChange = { maizeRate = it },
                        label = {
                            Text(text = if (lang == "en") "Maize (per maund)" else "Maize (per maund)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Corn,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    Button(
                        onClick = {
                            // Navigate back home
                            navController.navigate(Screen.Home.route) { NavOptions.popUpTo(Screen.Home.route) }
                        }
                        modifier = Modifier.fillMaxWidth(),
                        backgroundColor = Color(0xFF1B5E20)
                    ) {
                        Text(
                            text = if (lang == "en") "Refresh" else "Refresh karein",
                            color = Color.White,
                            modifier = Modifier.padding(12.dp)
                        )
                    }

                    // Last updated text
                    Text(
                        text = if (lang == "en") "Last updated: Just now" else "Last updated: Already ab",
                        color = Color(0xFF658567),
                        modifier = Modifier.padding(top = 20.dp)
                    )
                }
            }
        }
    }
}