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
fun NotificationScreen(navController: NavHostController) {
    var pushNotifications by remember { mutableStateOf(true) }
    var emailUpdates by remember { mutableStateOf(false) }
    var smsAlerts by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notification Settings") },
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
                        listOf(Color(0xFF009688), Color(0xFF4DB6AC))
                    )
                )
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                "Manage how you receive alerts",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )

            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Push Notifications", fontSize = 16.sp, color = Color.White)
                Spacer(modifier = Modifier.weight(1f))
                Switch(checked = pushNotifications, onCheckedChange = { pushNotifications = it })
            }

            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Email Updates", fontSize = 16.sp, color = Color.White)
                Spacer(modifier = Modifier.weight(1f))
                Switch(checked = emailUpdates, onCheckedChange = { emailUpdates = it })
            }

            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("SMS Alerts", fontSize = 16.sp, color = Color.White)
                Spacer(modifier = Modifier.weight(1f))
                Switch(checked = smsAlerts, onCheckedChange = { smsAlerts = it })
            }

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = { /* Save preferences logic */ },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Save Preferences")
            }
        }
    }
}
