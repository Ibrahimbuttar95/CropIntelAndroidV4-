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
fun IrrigationScreen(navController: NavHostController, lang: String) {
    var cropName by remember { mutableStateOf("Wheat") }
    var evapotranspiration by remember { mutableStateOf("5.2") }
    var cropCoefficient by remember { mutableStateOf("1.15") }
    var areaBy remember { mutableStateOf("2.5") }
    var irrigationEfficiency by remember { mutableStateOf("85") }
    var irrigationVolume by remember { mutableStateOf("0.0") }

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
                    text = if (lang == "ur") "آبپاشی کا شیڈول" else "ET Irrigation Scheduler",
                    style = MaterialTheme.typography.h5,
                    color = Color(0xFFE8F5E8)
                )

                Text(
                    text = if (lang == "ur") "ET-based irrigation planning" else "Calculate irrigation volume using ET and crop coefficients",
                    color = Color(0xFF9DB89F),
                    modifier = Modifier.padding(top = 8.dp)
                )

                Column(
                    modifier = Modifier.padding(top = 24.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    OutlinedTextField(
                        value = cropName,
                        onValueChange = { cropName = it },
                        label = {
                            Text(text = if (lang == "en") "Crop" else "فل써پ")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Crop,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = evapotranspiration.toString(),
                        onValueChange = { evapotranspiration = it.toDoubleOrNull() ?: 5.2 },
                        label = {
                            Text(text = if (lang == "en") "ET Rate (mm/day)" else "ET Rate (mm/day)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Water,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = cropCoefficient.toString(),
                        onValueChange = { cropCoefficient = it.toDoubleOrNull() ?: 1.15 },
                        label = {
                            Text(text = if (lang == "en") "Crop Coefficient" else "Crop Coefficient")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.TrendingUp,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = area.toString(),
                        onValueChange = { area = it.toDoubleOrNull() ?: 2.5 },
                        label = {
                            Text(text = if (lang == "en") "Area (acres)" else "Area (acres)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Map,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = irrigationEfficiency.toString(),
                        onValueChange = { irrigationEfficiency = it.toDoubleOrNull() ?: 85.0 },
                        label = {
                            Text(text = if (lang == "en") "Irrigation Efficiency (%)" else "Irrigation Efficiency (%)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Battery,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    // Calculate button
                    Button(
                        onClick = {
                            // Calculate irrigation volume: ET * Kc * Area / Efficiency
                            val etRate = evapotranspiration
                            val kc = cropCoefficient
                            val areaAcres = area
                            val efficiency = irrigationEfficiency / 100.0
                            val dailyEt = etRate * kc * areaAcres
                            val irrigationVolumeLiters = dailyEt * 10.0  // Approximation: 1 mm over 1 acre ≈ 10 liters

                            this.irrigationVolume = irrigationVolumeLiters.toString()

                            // Navigate back home
                            navController.navigate(Screen.Home.route) { NavOptions.popUpTo(Screen.Home.route) }
                        }
                        modifier = Modifier.fillMaxWidth(),
                        backgroundColor = Color(0xFF1B5E20)
                    ) {
                        Text(
                            text = if (lang == "en") "Calculate" else "Calculate karein",
                            color = Color.White,
                            modifier = Modifier.padding(12.dp)
                        )
                    }

                    // Result display
                    Text(
                        text = if (lang == "en") "Required Irrigation Volume: ${irrigationVolume} L/day" else "Zaroorati Sinkhai Jama: ${irrigationVolume} L/day",
                        color = Color(0xFF658567),
                        modifier = Modifier.padding(top = 20.dp)
                    )
                }
            }
        }
    }
}