package com.example.spacefinder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.spacefinder.navigation.AppNavHost
import com.example.spacefinder.ui.screens.LoginScreen
import com.example.spacefinder.ui.screens.RegisterScreen


import com.example.spacefinder.ui.theme.SpaceFinderTheme
import com.example.spacefinder.ui.theme.screens.home.HomeScreen
import com.example.spacefinder.ui.theme.screens.splash.SplashScreen



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SpaceFinderTheme {
                Surface(
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Create navController instance
                AppNavHost()
                }
            }
        }
    }
}
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") { SplashScreen(navController) }
        composable("login") { LoginScreen(navController) }
        composable("register") { RegisterScreen(navController) }
        composable("home") { HomeScreen(navController) }
    }
}