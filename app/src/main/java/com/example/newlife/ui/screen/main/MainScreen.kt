package com.example.newlife.ui.screen.main

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.newlife.ui.components.buttons.navbar.NavItem
import com.example.newlife.ui.screen.pages.*
import com.example.newlife.ui.screens.ShopPage

@Composable
fun MainScreen(
    onOpenLoginClicked: () -> Unit,
) {
    var selectedIndex by remember { mutableStateOf(0) }
    var currentPage by remember { mutableStateOf("main") }

    val navItemList = listOf(
        NavItem("Adoptar", Icons.Default.FavoriteBorder, 0),
        NavItem("Ofrecer", Icons.Default.Star, 0),
        NavItem("Solicitudes", Icons.Default.Notifications, 5),
        NavItem("Tienda", Icons.Default.ShoppingCart, 0),
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                navItemList.forEachIndexed { index, navItem ->
                    NavigationBarItem(
                        selected = selectedIndex == index,
                        onClick = {
                            selectedIndex = index
                            currentPage = when (index) {
                                2 -> "requests"
                                3 -> "shop"       // 👈 Nueva ruta para tienda
                                4 -> "profile"
                                else -> "main"
                            }
                        },
                        icon = {
                            BadgedBox(badge = {
                                if (navItem.badgeCount > 0)
                                    Badge { Text(navItem.badgeCount.toString()) }
                            }) {
                                Icon(
                                    imageVector = navItem.icon,
                                    contentDescription = navItem.label
                                )
                            }
                        },
                        label = { Text(navItem.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        when (currentPage) {
            "main" -> {
                when (selectedIndex) {
                    0 -> AdoptScreen(
                        onOpenProfile = { currentPage = "profile" },
                        onOpenSettings = { currentPage = "settings" }
                    )
                    1 -> Text("Pantalla de Ofrecer", modifier = Modifier.fillMaxSize())
                    3 -> RequestsScreen(
                        onBack = {
                            currentPage = "main"
                            selectedIndex = 0
                        },
                        onOpenProfile = { currentPage = "profile" },
                        onOpenSettings = { currentPage = "settings" }
                    )
                }
            }



            // 👇 Agrega esto
            "shop" -> ShopPage(
                onOpenProfile = { currentPage = "profile" },
                onOpenSettings = { currentPage = "settings" },
                onBack = {
                    currentPage = "main"
                    selectedIndex = 0
                }
            )

            "requests" -> RequestsScreen(
                onOpenProfile = { currentPage = "profile" },
                onOpenSettings = { currentPage = "settings" },
                onBack = {
                    currentPage = "main"
                    selectedIndex = 0
                }
            )

            "profile" -> ProfileScreen(
                onOpenLoginClicked = onOpenLoginClicked,
                onBack = {
                    currentPage = "main"
                    selectedIndex = 0
                }
            )

            "settings" -> SettingsScreen(
                onBack = {
                    currentPage = "main"
                    selectedIndex = 0
                }
            )
        }

    }
}
