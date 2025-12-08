package com.example.newlife.ui.screen.container

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.newlife.ui.screen.login.LoginScreen
import com.example.newlife.ui.screen.main.MainScreen
import com.example.newlife.ui.screen.pages.ProfileScreen
import com.example.newlife.ui.screen.recoverpassword.RecoverPasswordScreen
import com.example.newlife.ui.screen.register.RegisterScreen

@Composable
fun ScreenContainer() {
    val navHost = rememberNavController()

    NavHost(
        navController = navHost,
        startDestination = NavGraph.Login.route
    ) {
        composable(NavGraph.Login.route) {
            LoginScreen(
                onOpenRegisterClicked = { navHost.navigate(NavGraph.Register.route) },
                onOpenRecoverClicked = { navHost.navigate(NavGraph.Recover.route) },
                onOpenMainClicked = { navHost.navigate(NavGraph.Main.route) }
            )
        }

        composable(NavGraph.Register.route) {
            RegisterScreen(
                onOpenLoginClicked = { navHost.navigate(NavGraph.Login.route) },
                onOpenRecoverClicked = { navHost.navigate(NavGraph.Recover.route) }
            )
        }

        composable(NavGraph.Recover.route) {
            RecoverPasswordScreen(
                onOpenLoginClicked = { navHost.navigate(NavGraph.Login.route) }
            )
        }

        composable(NavGraph.Main.route) {
            MainScreen(
                onOpenLoginClicked = {
                    navHost.navigate(NavGraph.Login.route) {
                        popUpTo(NavGraph.Main.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
