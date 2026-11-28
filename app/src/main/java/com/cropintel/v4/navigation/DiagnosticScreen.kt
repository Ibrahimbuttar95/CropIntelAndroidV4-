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
import com.cropintel.v4.model.PestDiseaseDiagnosis
import com.cropintel.v4.theme.CropIntelTheme

@Composable
fun DiagnosticScreen(navController: NavHostController, lang: String) {
    var diseaseNameEn by remember { mutableStateOf("") }
    var diseaseNameUr by remember { mutableStateOf("") }
    var targetCrop by remember { mutableStateOf("Wheat") }
    var confidence by remember { mutableStateOf(0.0) }
    var symptoms by remember { mutableStateOf("") }
    var chemicalControl by remember { mutableStateOf("") }
    var biologicalControl by remember { mutableStateOf("") }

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
                    text = if (lang == "ur") "کیڑوں اور بیماریوں کی تشخیص" else "Pest & Disease Diagnostic",
                    style = MaterialTheme.typography.h5,
                    color = Color(0xFFE8F5E8)
                )

                Text(
                    text = if (lang == "ur") "Beemar pasandida nashai" else "Diagnose crop diseases with confidence scores",
                    color = Color(0xFF9DB89F),
                    modifier = Modifier.padding(top = 8.dp)
                )

                Column(
                    modifier = Modifier.padding(top = 24.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    OutlinedTextField(
                        value = diseaseNameEn,
                        onValueChange = { diseaseNameEn = it },
                        label = {
                            Text(text = if (lang == "en") "Disease Name (English)" else "Beemar Naam (English)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Error,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = diseaseNameUr,
                        onValueChange = { diseaseNameUr = it },
                        label = {
                            Text(text = if (lang == "ur") "Bimari ka Naam" else "Disease Name (Urdu)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Transparency,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = targetCrop,
                        onValueChange = { targetCrop = it },
                        label = {
                            Text(text = if (lang == "en") "Target Crop" else "Target Crop")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Plant,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = String.format("%.2f", confidence),
                        onValueChange = { confidence = it.toDoubleOrNull() ?: 0.0 },
                        label = {
                            Text(text = if (lang == "en") "Confidence (%)" else "Confidence (%)")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = symptoms,
                        onValueChange = { symptoms = it },
                        label = {
                            Text(text = if (lang == "en") "Symptoms" else "Lक्षण")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Notifications,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = chemicalControl,
                        onValueChange = { chemicalControl = it },
                        label = {
                            Text(text = if (lang == "en") "Chemical Control" else "Kemikal Controle")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Flask,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    OutlinedTextField(
                        value = biologicalControl,
                        onValueChange = { biologicalControl = it },
                        label = {
                            Text(text = if (lang == "en") "Biological Control" else "Biological Controle")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.TrendingNeutral,
                                contentDescription = null,
                                tint = Color(0xFF658567)
                            )
                        }
                    )

                    Button(
                        onClick = {
                            // Save diagnosis using PestDiseaseDiagnosis model
                            val diagnosis = PestDiseaseDiagnosis(
                                id = java.util.UUID.randomUUID().toString(),
                                diseaseNameEn = diseaseNameEn,
                                diseaseNameUr = diseaseNameUr,
                                targetCrop = targetCrop,
                                confidence = confidence,
                                symptoms = listOf(symptoms),
                                chemicalControl = chemicalControl,
                                biologicalControl = biologicalControl
                            )
                            // Navigate back home on success
                            navController.navigate(Screen.Home.route) { NavOptions.popUpTo(Screen.Home.route) }
                        }
                        modifier = Modifier.fillMaxWidth(),
                        backgroundColor = Color(0xFF1B5E20)
                    ) {
                        Text(
                            text = if (lang == "en") "Diagnose" else "Diagnose karein",
                            color = Color.White,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }
    }
}