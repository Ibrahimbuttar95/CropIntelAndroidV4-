package com.cropintel.v4.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ToolbarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.textUnit24
import androidx.navigation.compose.NavOptions
import androidx.navigation.compose.navigate
import com.cropintel.v4.model.CropItem
import com.cropintel.v4.model.PestDiseaseDiagnosis
import com.cropintel.v4.model.SoilConditionData
import com.cropintel.v4.theme.CropIntelTheme

@Composable
fun HomeScreen(
    navController: NavHostController,
    lang: String,
    onLanguageToggle: () -> Unit
) {
    CropIntelTheme {
        TopAppBar(
            title = {
                if (lang == "ur") {
                    Text(
                        text = stringResource(id = R.string.app_name),
                        color = Color.White,
                        style = androidx.compose.material3.typography.h6
                    )
                } else {
                    Text(
                        text = "CropIntel v4",
                        color = Color.White,
                        style = androidx.compose.material3.typography.h6
                    )
                }
            },
            leadingIcon = {
                IconButton(
                    onClick = onLanguageToggle
                ) {
                    Text(
                        if (lang == "en") "اردو" else "EN",
                        color = Color.White
                    )
                }
            },
            colors = TopAppBarDefaults.alphaTopAppBarColor(Color(0xFF1B5E20)),
            modifier = Modifier.fillMaxWidth()
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            // Welcome message
            Text(
                text = if (lang == "en") {
                    "Welcome to CropIntel v4\n\nManage your crops, check soil conditions, diagnose pests & diseases, schedule irrigation, calculate NPK fertilizers, and check market rates."
                } else {
                    "کرپ انٹیل 4 میں آپ کا स्वागत ہے\n\nاپنا فصل مدیریت کریں, मिट्टी की हालत chk करें, कीट रोगों का निदान करें, सिंचाई योजना बनाएं, NPK खाद की गणना करें, और दरिंदे दरें chk करें।"
                ),
                fontSize = 18.sp,
                color = androidx.compose.ui.graphics.Color(0xFFE8F5E8),
                textAlign = androidx.compose.ui.Alignment.CenterAlignment,
                modifier = Modifier.size(200.dp, 150.dp)
            )

            // Feature overview cards row
            // Since we have 6 features, we'll show 3 prominent ones on Home
            // with navigation options
            // For now, show clickable overview
            androidx.compose.foundation.layout.Column(
                modifier = Modifier.padding(vertical = 32.dp),
                horizontalAlignment = androidx.compose.ui.Alignment.HorizontalStart
            ) {
                // Crop Management Card
                FeatureCard(
                    icon = "🌾",
                    title = {
                        if (lang == "en") "Crop Management" else "فصلوں کا انتظام"
                    },
                    subtitle = {
                        if (lang == "en") "Track crop cycles, varieties, and yield targets" else "فسلوں کے farms, varieties, aur yield targets track karein"
                    },
                    onClick = {
                        navController.navigate(Screen.Crops.route) { NavOptions.popUpTo(Screen.Home.route) }
                    },
                    lang = lang
                )

                // Soil Condition Card
                FeatureCard(
                    icon = "🌱",
                    title = {
                        if (lang == "en") "Soil Condition" else "مٹی کی حالت"
                    },
                    subtitle = {
                        if (lang == "en") "Analyze pH, nitrogen, phosphorus, potassium, and organic matter" else "pH, nitrogen, phosphorus, potassium, aur organic matter analyze karein"
                    },
                    onClick = {
                        navController.navigate(Screen.Soil.route) { NavOptions.popUpTo(Screen.Home.route) }
                    },
                    lang = lang
                )

                // Diagnostic Card
                FeatureCard(
                    icon = "🔍",
                    title = {
                        if (lang == "en") "Pest & Disease Diagnostic" else "کیڑوں اور بیماریوں کی تشخیص"
                    },
                    subtitle = {
                        if (lang == "en") "Diagnose crop diseases with confidence scores and treatment options" else "crop diseases diagnose karein confidence scores aur treatment options ke sath"
                    },
                    onClick = {
                        navController.navigate(Screen.Diagnostic.route) { NavOptions.popUpTo(Screen.Home.route) }
                    },
                    lang = lang
                )
            }
        }
    }
}

@Composable
fun FeatureCard(
    icon: String,
    title: androidx.compose.ui.Composable<androidx.compose.ui.Modifier>,
    subtitle: androidx.compose.ui.Composable<androidx.compose.ui.Modifier>,
    onClick: () -> Unit,
    lang: String
) {
    androidx.compose.foundation.layout.ClickableCard(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp)
            .size(350.dp)
    ) {
        androidx.compose.foundation.layout.Row(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = androidx.compose.ui.Alignment.HorizontalCenter
        ) {
            // Icon placeholder - using text as icon indicator
            Text(
                text = icon,
                fontSize = 40.sp,
                alignment = androidx.compose.ui.Alignment.CenterStart
            )

            androidx.compose.foundation.layout.Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
                horizontalAlignment = androidx.compose.ui.Alignment.Start
            ) {
                title
                subtitle
            }
        }

        // Arrow indicator
        Text(
            text = "→",
            fontSize = 24.sp,
            alignment = androidx.compose.ui.Alignment.CenterEnd,
            color = androidx.compose.ui.graphics.Color(0xFF658567)
        )
    }
}