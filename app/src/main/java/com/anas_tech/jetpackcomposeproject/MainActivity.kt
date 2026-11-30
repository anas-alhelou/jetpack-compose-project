package com.anas_tech.jetpackcomposeproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.anas_tech.jetpackcomposeproject.screens.CategoryItemsScreen
import com.anas_tech.jetpackcomposeproject.screens.LoginScreen
import com.anas_tech.jetpackcomposeproject.screens.MainScreen
import com.anas_tech.jetpackcomposeproject.screens.ProductDetails
import com.anas_tech.jetpackcomposeproject.screens.SplashScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = "splash_screen",
            ) {
                composable("splash_screen") { SplashScreen(navController) }
                composable("login_screen") { LoginScreen(navController) }
                composable("main_screen") { MainScreen(navController) }
                composable("product_details") { ProductDetails(navController) }
                composable("category_items") {  CategoryItemsScreen (navController) }
                composable("orders_screen") {  OrdersScreen () }
            }
        }
    }
}
