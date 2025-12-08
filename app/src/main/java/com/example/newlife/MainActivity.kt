package com.example.newlife

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.newlife.ui.screen.container.ScreenContainer
import com.example.newlife.ui.screen.login.LoginScreen
import com.example.newlife.ui.screen.main.MainScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScreenContainer()
            //MainScreen()
        }
    }
}
