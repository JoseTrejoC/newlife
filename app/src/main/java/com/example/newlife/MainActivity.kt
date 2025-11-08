package com.example.newlife

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.newlife.ui.screen.container.NavGraph
import com.example.newlife.ui.screen.container.ScreenContainer
import com.example.newlife.ui.screen.login.LoginScreen
import com.example.newlife.ui.screen.main.MainScreen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScreenContainer()
//            val navHost = rememberNavController()
//
//            MainScreen(
//                onOpenLoginClicked = {
//                    navHost.navigate(NavGraph.Login.route) {
//                        popUpTo(NavGraph.Main.route) { inclusive = true }
//                    }
//                }
//            )

        }
    }
}
