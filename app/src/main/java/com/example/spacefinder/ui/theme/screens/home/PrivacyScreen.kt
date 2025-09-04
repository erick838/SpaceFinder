package com.example.spacefinder.ui.theme.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.spacefinder.navigation.ROUTE_SETTINGS

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyScreen(navController: NavHostController) {
    var locationAccess by remember { mutableStateOf(true) }
    var dataSharing by remember { mutableStateOf(false) }
    var personalizedAds by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Privacy Settings") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigate(ROUTE_SETTINGS) }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF1E88E5), Color(0xFF64B5F6))
                    )
                )
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                "Control your privacy preferences",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )

            // 🔹 Location Access
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Location Access", fontSize = 16.sp, color = Color.White)
                    Text(
                        "Allow SpaceFinder to use your location for better recommendations.",
                        fontSize = 12.sp,
                        color = Color.LightGray
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Switch(checked = locationAccess, onCheckedChange = { locationAccess = it })
            }

            // 🔹 Data Sharing
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Data Sharing", fontSize = 16.sp, color = Color.White)
                    Text(
                        "Share anonymized usage data to improve app performance.",
                        fontSize = 12.sp,
                        color = Color.LightGray
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Switch(checked = dataSharing, onCheckedChange = { dataSharing = it })
            }

            // 🔹 Personalized Ads
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Personalized Ads", fontSize = 16.sp, color = Color.White)
                    Text(
                        "Get ads tailored to your preferences and searches.",
                        fontSize = 12.sp,
                        color = Color.LightGray
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Switch(checked = personalizedAds, onCheckedChange = { personalizedAds = it })
            }

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = { /* Save Privacy Preferences */ },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White)
            ) {
                Text("Save Privacy Preferences", color = Color.Black)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                "By using SpaceFinder, you agree to our Terms & Conditions.",
                fontSize = 14.sp,
                color = Color.White
            )

            TextButton(
                onClick = { /* Navigate to Terms & Conditions Screen */ },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("View Terms & Conditions", fontWeight = FontWeight.Bold, color = Color.Yellow)
            }
        }
    }
}
