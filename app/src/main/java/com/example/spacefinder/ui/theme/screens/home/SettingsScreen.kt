@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.spacefinder.ui.theme.screens.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.spacefinder.navigation.ROUTE_ACCOUNT
import com.example.spacefinder.navigation.ROUTE_NOTIFICATIONS
import com.example.spacefinder.navigation.ROUTE_PRIVACY
import com.example.spacefinder.navigation.ROUTE_ABOUT

@Composable
fun SettingsScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            // Section Title
            Text("General", fontSize = 18.sp, modifier = Modifier.padding(bottom = 8.dp))

            // Account
            SettingItem("Account") {
                navController.navigate(ROUTE_ACCOUNT)
            }

            Divider()

            // Notifications
            SettingItem("Notifications") {
                navController.navigate(ROUTE_NOTIFICATIONS)
            }

            Divider()

            // Privacy
            SettingItem("Privacy") {
                navController.navigate(ROUTE_PRIVACY)
            }

            Divider()

            // About
            SettingItem("About") {
                navController.navigate(ROUTE_ABOUT)
            }
        }
    }
}

@Composable
fun SettingItem(title: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = title, fontSize = 16.sp)
        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Go")
    }
}
