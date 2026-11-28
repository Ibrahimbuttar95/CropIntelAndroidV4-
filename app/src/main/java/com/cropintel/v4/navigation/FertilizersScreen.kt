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
import com.cropintel.v4.model.CropItem
import com.cropintel.v4.theme.CropIntelTheme

@Composable
fun FertilizersScreen(navController: NavHostController, lang: String) {
    var cropName by remember { mutableStateOf("Wheat") }
    var areaBy remember { mutableStateOf("2.5") }
    var nitrogenNeed by remember { mutableStateOf("100") }
    var phosphorusNeed by remember { mutableStateOf("50") }
    var potassiumNeed by remember { mutableStateOf("50") }
    var nitrogenApplied by remember { mutableStateOf("0") }
    var phosphorusApplied by remember { mutableStateOf("0") }
    var potassiumApplied by remember { mutableStateOf("0") }
    var recommendation by remember { mutableStateOf("") }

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
                    text = if (lang == "ur") "کھاد کا حساب" else "NPK Calculator",
                    style = MaterialTheme.typography.h5,
                    color = Color(0xFFE8F5E8)
                )

                Text(
                    text = if (lang == "ur") "NPK needs calculate karein" else "Calculate NPK fertilizer requirements based on crop and area",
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
                        value = nitrogenNeed.toString(),
                        onValueChange = { nitrogenNeed = it },
                        label = {
                            Text(text = if (lang == "en") "N Need (kg/ha)" else "N Need (kg/ha)")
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
                        value = phosphorusNeed.toString(),
                        onValueChange = { phosphorusNeed = it },
                        label = {
                            Text(text = if (lang == "en") "P Need (kg/ha)" else "P Need (kg/ha)")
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
                        value = potassiumNeed.toString(),
                        onValueChange = { potassiumNeed = it },
                        label = {
                            Text(text = if (lang == "en") "K Need (kg/ha)" else "K Need (kg/ha)")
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
                        value = nitrogenApplied.toString(),
                        onValueChange = { nitrogenApplied = it },
                        label = {
                            Text(text = if (lang == "en") "N Applied (kg/ha)" else "N Applied (kg/ha)")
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
                        value = phosphorusApplied.toString(),
                        onValueChange = { phosphorusApplied = it },
                        label = {
                            Text(text = if (lang == "en") "P Applied (kg/ha)" else "P Applied (kg/ha)")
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
                        value = potassiumApplied.toString(),
                        onValueChange = { potassiumApplied = it },
                        label = {
                            Text(text = if (lang == "en") "K Applied (kg/ha)" else "K Applied (kg/ha)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.PowerOff,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = recommendation,
                        onValueChange = { recommendation = it },
                        label = {
                            Text(text = if (lang == "en") "Recommendation" else "Mashwara")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Description,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    Button(
                        onClick = {
                            // Calculate NPK recommendations based on crop and need vs applied
                            val nNeed = nitrogenNeed.toDouble()
                            val pNeed = phosphorusNeed.toDouble()
                            val kNeed = potassiumNeed.toDouble()
                            val nApplied = nitrogenApplied.toDouble()
                            val pApplied = phosphorusApplied.toDouble()
                            val kApplied = potassiumApplied.toDouble()

                            // Simple recommendation: recommend difference between need and applied
                            val nRec = if (nNeed > nApplied) "${nNeed - nApplied} kg/ha" else "Sufficient"
                            val pRec = if (pNeed > pApplied) "${pNeed - pApplied} kg/ha" else "Sufficient"
                            val kRec = if (kNeed > kApplied) "${kNeed - kApplied} kg/ha" else "Sufficient"

                            this.recommendation = if (lang == "en") {
                                "NPK Recommendation:\nN: $nRec\nP: $pRec\nK: $kRec"
                            } else {
                                "کھاد کی مashwara:\nN: $nRec\nP: $pRec\nK: $kRec"
                            }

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

                    // Recommendation display
                    Text(
                        text = recommendation,
                        color = Color(0xFF658567),
                        modifier = Modifier.padding(top = 20.dp),
                        style = MaterialTheme.typography.body2
                    )
                }
            }
        }
    }
}