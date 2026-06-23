package com.example.pr26nemitkopr24106.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pr26nemitkopr24106.screens.*

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Wallet : Screen("wallet")
    object Orders : Screen("orders")
    object Profile : Screen("profile")
    object AddPayment : Screen("add_payment")
    object Tracking : Screen("tracking")
    object DeliverySuccess : Screen("delivery_success")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Wallet.route) {
        composable(Screen.Home.route) { HomeScreen(navController) }
        composable(Screen.Wallet.route) { WalletScreen(navController) }
        composable(Screen.Orders.route) { OrdersScreen(navController) }
        composable(Screen.Profile.route) { ProfileScreen(navController) }
        composable(Screen.AddPayment.route) { AddPaymentMethodScreen(navController) }
        composable(Screen.Tracking.route) { TrackingPackageScreen(navController) }
        composable(Screen.DeliverySuccess.route) { DeliverySuccessfulScreen(navController) }
    }
}
