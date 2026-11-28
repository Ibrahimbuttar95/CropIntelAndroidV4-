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
import com.cropintel.v4.model.SoilConditionData
import com.cropintel.v4.theme.CropIntelTheme

@Composable
fun SoilScreen(navController: NavHostController, lang: String) {
    var ph by remember { mutableStateOf(6.5) }
    var nitrogenPpm by remember { mutableStateOf(120.0) }
    var phosphorusPpm by remember { mutableStateOf(45.0) }
    var potassiumPpm by remember { mutableStateOf(80.0) }
    var organicMatterPercent by remember { mutableStateOf(1.5) }
    var electricalConductivity by remember { mutableStateOf(0.35) }
    var moisturePercent by remember { mutableStateOf(40.0) }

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
                    text = if (lang == "ur") "مٹی کی حالت" else "Soil Condition",
                    style = MaterialTheme.typography.h5,
                    color = Color(0xFFE8F5E8)
                )

                Text(
                    text = if (lang == "ur") "مٹی کی qualidade analyzing" else "Analyze soil pH, nutrients, and moisture levels",
                    color = Color(0xFF9DB89F),
                    modifier = Modifier.padding(top = 8.dp)
                )

                Column(
                    modifier = Modifier.padding(top = 24.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    OutlinedTextField(
                        value = ph.toString(),
                        onValueChange = { ph = it.toDouble() },
                        label = {
                            Text(text = if (lang == "en") "pH Level" else "pH سطح")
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
                        value = nitrogenPpm.toString(),
                        onValueChange = { nitrogenPpm = it.toDouble() },
                        label = {
                            Text(text = if (lang == "en") "Nitrogen (ppm)" else "Nitrogen (ppm)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Leaf,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = phosphorusPpm.toString(),
                        onValueChange = { phosphorusPpm = it.toDouble() },
                        label = {
                            Text(text = if (lang == "en") "Phosphorus (ppm)" else "Phosphorus (ppm)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.ColorLens,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = potassiumPpm.toString(),
                        onValueChange = { potassiumPpm = it.toDouble() },
                        label = {
                            Text(text = if (lang == "en") "Potassium (ppm)" else "Potassium (ppm)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Power,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = organicMatterPercent.toString(),
                        onValueChange = { organicMatterPercent = it.toDouble() },
                        label = {
                            Text(text = if (lang == "en") "Organic Matter (%)" else "Organic Matter (%)")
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
                        value = electricalConductivity.toString(),
                        onValueChange = { electricalConductivity = it.toDouble() },
                        label = {
                            Text(text = if (lang == "en") "EC (dS/m)" else "EC (dS/m)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Swipe,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = moisturePercent.toString(),
                        onValueChange = { moisturePercent = it.toDouble() },
                        label = {
                            Text(text = if (lang == "en") "Moisture (%)" else "Moisture (%)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector =Icons.Default.WaterDrop,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    Button(
                        onClick = {
                            // Save soil data using SoilConditionData model
                            val soilData = SoilConditionData(
                                ph = ph,
                                nitrogenPpm = nitrogenPpm,
                                phosphorusPpm = phosphorusPpm,
                                potassiumPpm = potassiumPpm,
                                organicMatterPercent = organicMatterPercent,
                                electricalConductivity = electricalConductivity,
                                moisturePercent = moisturePercent
                            )
                            // Navigate back home on success
                            navController.navigate(Screen.Home.route) { NavOptions.popUpTo(Screen.Home.route) }
                        }
                        modifier = Modifier.fillMaxWidth(),
                        backgroundColor = Color(0xFF1B5E20)
                    ) {
                        Text(
                            text = if (lang == "en") "Save Analysis" else "Analyze Save karein",
                            color = Color.White,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }
    }
}