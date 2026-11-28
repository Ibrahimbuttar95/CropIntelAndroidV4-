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
fun CropsScreen(navController: NavHostController, lang: String) {
    var cropName by remember { mutableStateOf("Wheat") }
    var cropVariety by remember { mutableStateOf("Basmati") }
    var cropSeason by remember { mutableStateOf("Kharif") }
    var cropDuration by remember { mutableStateOf("120") }
    var cropTargetYield by remember { mutableStateOf("25.5") }
    var cropNameUr by remember { mutableStateOf(" گندम") }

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
                    text = if (lang == "ur") "فصلوں کا انتظام" else "Crop Management",
                    style = MaterialTheme.typography.h5,
                    color = Color(0xFFE8F5E8)
                )

                Text(
                    text = if (lang == "ur") "فل써پ کے فوائد اور mushakilat ko manage karein" else "Manage crop cycles, varieties, and track yield targets",
                    color = Color(0xFF9DB89F),
                    modifier = Modifier.padding(top = 8.dp)
                )

                // Crop form using model data
                Column(
                    modifier = Modifier.padding(top = 24.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    OutlinedTextField(
                        value = cropName,
                        onValueChange = { cropName = it },
                        label = {
                            Text(text = if (lang == "en") "Crop Name" else "فل써پ کا نام")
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
                        value = cropVariety,
                        onValueChange = { cropVariety = it },
                        label = {
                            Text(text = if (lang == "en") "Variety" else "Variety")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.LocalFlower,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = cropSeason,
                        onValueChange = { cropSeason = it },
                        label = {
                            Text(text = if (lang == "en") "Season" else "Season")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.CalendarToday,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = cropDuration,
                        onValueChange = { cropDuration = it },
                        label = {
                            Text(text = if (lang == "en") "Duration (days)" else "مقدار (Roz)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.AccessTime,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = cropTargetYield,
                        onValueChange = { cropTargetYield = it },
                        label = {
                            Text(text = if (lang == "en") "Target Yield (maunds/acre)" else "Markazi yield (maunds/acre)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.TrendingUp,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    Button(
                        onClick = {
                            // Save crop data using CropItem model
                            val newCrop = CropItem(
                                id = java.util.UUID.randomUUID().toString(),
                                nameEn = cropName,
                                nameUr = cropNameUr,
                                variety = cropVariety,
                                season = cropSeason,
                                durationDays = cropDuration.toInt(),
                                targetYieldMaundsPerAcre = cropTargetYield.toDouble()
                            )
                            // Navigate back home on success
                            navController.navigate(Screen.Home.route) { NavOptions.popUpTo(Screen.Home.route) }
                        }
                        modifier = Modifier.fillMaxWidth(),
                        backgroundColor = Color(0xFF1B5E20)
                    ) {
                        Text(
                            text = if (lang == "en") "Save Crop" else "فل써پ Save karein",
                            color = Color.White,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }
    }
}