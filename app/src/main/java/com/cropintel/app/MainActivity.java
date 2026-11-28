package com.cropintel.v4;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.setContent;
import androidx.activity.enableEdgeToEdge;
import androidx.compose.foundation.layout.fillMaxSize;
import androidx.compose.foundation.layout.padding;
import androidx.compose.material3.Scaffold;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.saveInstanceState;
import androidx.compose.ui.Modifier;
import androidx.navigation.NavController;
import androidx.navigation.compose.NavHostController;
import androidx.navigation.compose.rememberNavController;
import com.cropintel.v4.navigation.NavGraph;
import com.cropintel.v4.theme.CropIntelTheme;

public class MainActivity extends ComponentActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        enableEdgeToEdge();

        // Handle language from saved instance state or default to "en"
        String lang = savedInstanceState != null ?
                savedInstanceState.getString("lang") : "en";

        setContent {
            CropIntelTheme {
                val navController = rememberNavController();
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        BottomNavigation(navController = navController, lang = lang, onLanguageToggle = {})
                    }
                ) { innerPadding ->
                    NavGraph(
                        navController = navController,
                        lang = lang,
                        onLanguageToggle = { /* TODO: implement language toggle */ }
                    )
                }
            }
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        // Save current language state
        outState.putString("lang", "en");  // Will be updated when toggle implemented
    }
}