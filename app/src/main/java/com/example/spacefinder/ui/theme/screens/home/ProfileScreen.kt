package com.example.spacefinder.ui.theme.screens.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.spacefinder.R
import com.example.spacefinder.data.AuthViewModel

@Composable
fun ProfileScreen(navController: NavHostController) {
    val context = LocalContext.current
    val authViewModel = remember { AuthViewModel(navController, context) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF90EE90))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Profile picture
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground), // placeholder
            contentDescription = "Profile picture",
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(Color.Gray)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // User info (later you can bind Firebase data here)
        Text("Eric Kinuthia", fontSize = 20.sp, color = Color.Black)
        Text("eric@example.com", fontSize = 14.sp, color = Color.DarkGray)

        Spacer(modifier = Modifier.height(24.dp))

        // Profile options
        ProfileItem(
            icon = Icons.Default.Favorite,
            title = "My Favorites",
            onClick = { navController.navigate("favorites") }
        )
        ProfileItem(
            icon = Icons.Default.Home,
            title = "My Listings",
            onClick = { navController.navigate("listProperty") }
        )
        ProfileItem(
            icon = Icons.Default.Notifications,
            title = "Notifications",
            onClick = { navController.navigate("notifications") }
        )
        ProfileItem(
            icon = Icons.Default.Settings,
            title = "Settings",
            onClick = { navController.navigate("settings") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Logout button
        Button(
            onClick = { authViewModel.logout() },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Logout", color = Color.White)
        }
    }
}

@Composable
fun ProfileItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            modifier = Modifier.size(24.dp),
            tint = Color(0xFFFF9A9E)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title,
            fontSize = 16.sp,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = Icons.Default.KeyboardArrowRight,
            contentDescription = "Go"
        )
    }
}
