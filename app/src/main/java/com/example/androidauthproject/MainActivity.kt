package com.example.androidauthproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.androidauthproject.network.NetworkManager
import com.example.androidauthproject.ui.DashboardScreen
import com.example.androidauthproject.ui.LoginScreen
import com.example.androidauthproject.ui.SignUpScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        NetworkManager.init(applicationContext)
        setContent {
            FitnessApp()
        }
    }
}

@Composable
fun FitnessApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(onNavigateToSignUp = { navController.navigate("signup") },
                onLoginSuccess = { navController.navigate("dashboard") })
        }
        composable("signup") {
            SignUpScreen(onNavigateToLogin = { navController.popBackStack() },
                onSignUpSuccess = { navController.navigate("dashboard") })
        }
        composable("dashboard") {
            DashboardScreen()
        }
    }
}