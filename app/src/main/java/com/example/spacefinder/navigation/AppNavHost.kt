@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.spacefinder.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.spacefinder.ui.screens.LoginScreen
import com.example.spacefinder.ui.screens.RegisterScreen

import com.example.spacefinder.ui.theme.screens.home.HomeScreen

import com.example.spacefinder.ui.theme.screens.home.PropertydisplayScreen
import com.example.spacefinder.ui.theme.screens.property.PropertyListScreen
import com.example.spacefinder.ui.theme.screens.settings.SettingsScreen
import com.example.spacefinder.ui.theme.screens.splash.SplashScreen
import com.example.spacefinder.ui.theme.screens.profile.ProfileScreen
import com.example.spacefinder.ui.theme.screens.settings.AboutScreen
import com.example.spacefinder.ui.theme.screens.settings.AccountScreen
import com.example.spacefinder.ui.theme.screens.settings.NotificationScreen
import com.example.spacefinder.ui.theme.screens.settings.PrivacyScreen
import com.faith.firstapplication.screens.property.AddPropertyScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH
) {
    NavHost(
        navController, startDestination, modifier
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController)
        }

        composable(ROUTE_LOGIN) {
            LoginScreen(navController)
        }

        composable(ROUTE_REGISTER) {
            RegisterScreen(navController)
        }

        // ➕ Property List
        composable(ROUTE_LISTPROPERTY) {
            PropertydisplayScreen(navController)
        }

        // 🏠 Home
        composable(ROUTE_HOME) {
            HomeScreen(navController = navController)
        }

        // ➕ Add Property
        composable(ROUTE_ADDPROPERTY) {
            AddPropertyScreen(navController)
        }

        // 📝 Add Property Details
        composable(ROUTE_ADDPROPERTYDETAILS) {
             AddPropertyDetailScreen(navController)
        }
        // ⚙️ Settings
        composable("settings") {
            SettingsScreen(navController = navController)
        }

        composable(ROUTE_ACCOUNT) {
            AccountScreen(navController = navController)
        }

        composable(ROUTE_NOTIFICATIONS) {
            NotificationScreen(navController = navController)
        }

        composable(ROUTE_PRIVACY) {
            PrivacyScreen(navController = navController)
        }

        composable(ROUTE_ABOUT) {
            AboutScreen(navController = navController)
        }

        // 👤 Profile
        composable(ROUTE_PROFILE) {
            ProfileScreen(navController = navController)
        }
    }
}

@Composable
fun AddPropertyDetailScreen(x0: NavHostController) {
    TODO("Not yet implemented")
}






