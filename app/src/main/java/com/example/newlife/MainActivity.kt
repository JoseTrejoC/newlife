package com.example.newlife

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
<<<<<<< HEAD
import com.example.newlife.ui.screen.container.ScreenContainer
import com.example.newlife.ui.screen.login.LoginScreen
import com.example.newlife.ui.screen.main.MainScreen
=======
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.newlife.ui.screen.container.NavGraph
import com.example.newlife.ui.screen.container.ScreenContainer
import com.example.newlife.ui.screen.login.LoginScreen
import com.example.newlife.ui.screen.main.MainScreen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScreenContainer()
<<<<<<< HEAD
            //MainScreen()
=======
//            val navHost = rememberNavController()
//
//            MainScreen(
//                onOpenLoginClicked = {
//                    navHost.navigate(NavGraph.Login.route) {
//                        popUpTo(NavGraph.Main.route) { inclusive = true }
//                    }
//                }
//            )

>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
        }
    }
}
