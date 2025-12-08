package com.example.newlife.ui.screen.main

<<<<<<< HEAD
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
=======
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cottage
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ShoppingCart
>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
<<<<<<< HEAD
import com.example.newlife.ui.components.buttons.navbar.NavItem
import com.example.newlife.ui.screen.pages.*
import com.example.newlife.ui.screens.ShopPage

=======
import com.example.newlife.R
import com.example.newlife.data.model.Pet
import com.example.newlife.ui.components.buttons.navbar.NavItem
import com.example.newlife.ui.screen.pages.*

@OptIn(ExperimentalMaterial3Api::class)
>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
@Composable
fun MainScreen(
    onOpenLoginClicked: () -> Unit,
) {
    var selectedIndex by remember { mutableStateOf(0) }
<<<<<<< HEAD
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
=======
    var currentPage by remember { mutableStateOf<String>("adopt") }
    var selectedPet by remember { mutableStateOf<Pet?>(null) }

    val navItemList = listOf(
        NavItem("Adoptar", Icons.Default.Favorite, 0),
        NavItem("Ofrecer", Icons.Default.Cottage, 0),
        NavItem("Solicitudes", Icons.Default.Notifications, 3),
        NavItem("Tienda", Icons.Default.ShoppingCart, 0),
    )

    val pets = listOf(
        Pet(1, "Milo", 3, "Mestizo", "Perros", "Milo es un perrito muy juguetón y cariñoso...", R.drawable.milo, "Mediano", "Macho", "Joven", color = "No especificado", location = "No especificada"),
        Pet(2, "Luna", 1, "Poodle", "Perros", "Luna es una cachorrita adorable y muy inteligente...", R.drawable.milo, "Pequeño", "Hembra", "Cachorro", color = "No especificado", location = "No especificada"),
        Pet(3, "Oreo", 2, "Munchkin", "Gatos", "Oreo es un gato tranquilo y muy mimoso...", R.drawable.milo, "Mediano", "Macho", "Joven", color = "No especificado", location = "No especificada"),
        Pet(4, "Nala", 2, "Siames", "Gatos", "Nala es una gatita curiosa y aventurera...", R.drawable.milo, "Pequeño", "Hembra", "Joven", color = "No especificado", location = "No especificada"),
        Pet(5, "Kira", 1, "Hamster", "Roedores", "Kira es una hamster muy activa y divertida...", R.drawable.milo, "Pequeño", "Hembra", "Cachorro", color = "No especificado", location = "No especificada"),
        Pet(6, "Toby", 4, "Golden Retriever", "Perros", "Toby es un perro leal y muy obediente...", R.drawable.milo, "Grande", "Macho", "Adulto", color = "No especificado", location = "No especificada"),
        Pet(7, "Mishi", 5, "Persa", "Gatos", "Mishi es un gato elegante y muy distinguido...", R.drawable.milo, "Mediano", "Hembra", "Adulto", color = "No especificado", location = "No especificada")
    )

    val primaryColor = Color(0xFFEB8069)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (selectedPet == null) {
                NavigationBar(
                    containerColor = Color.White
                ) {
                    navItemList.forEachIndexed { index, navItem ->
                        NavigationBarItem(
                            selected = selectedIndex == index,
                            onClick = {
                                selectedIndex = index
                                currentPage = when (index) {
                                    0 -> "adopt"
                                    1 -> "offer"
                                    2 -> "requests"
                                    3 -> "shop"
                                    else -> "adopt"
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
                            label = { Text(navItem.label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = primaryColor,
                                selectedTextColor = primaryColor,
                                unselectedIconColor = Color(0xFF606060),
                                unselectedTextColor = Color(0xFF606060),
                                indicatorColor = Color(0xFFFFE4E1)
                            )
                        )
                    }
>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
                }
            }
        }
    ) { innerPadding ->
<<<<<<< HEAD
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

=======
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            if (selectedPet != null) {
                PetDetailScreen(
                    pet = selectedPet!!,
                    onBack = { selectedPet = null },
                    onAdoptClick = { /* Lógica para iniciar la adopción */ }
                )
            } else {
                when (currentPage) {
                    "adopt" -> AdoptPage(
                        pets = pets,
                        onPetClick = { pet -> selectedPet = pet },
                        onOpenProfile = { currentPage = "profile" },
                        onOpenSettings = { currentPage = "settings" }
                    )
                    "offer" -> OfferScreen(
                        onOpenProfile = { currentPage = "profile" },
                        onOpenSettings = { currentPage = "settings" }
                    )
                    "shop" -> ShopPage(
                        onOpenProfile = { currentPage = "profile" },
                        onOpenSettings = { currentPage = "settings" },
                        onBack = {
                            currentPage = "adopt"
                            selectedIndex = 0
                        }
                    )
                    "requests" -> RequestsScreen(
                        onOpenProfile = { currentPage = "profile" },
                        onOpenSettings = { currentPage = "settings" },
                        onBack = {
                            currentPage = "adopt"
                            selectedIndex = 0
                        }
                    )
                    "profile" -> ProfileScreen(
                        onOpenLoginClicked = onOpenLoginClicked,
                        onBack = {
                            currentPage = "adopt"
                            selectedIndex = 0
                        }
                    )
                    "settings" -> SettingsScreen(
                        onBack = {
                            currentPage = "adopt"
                            selectedIndex = 0
                        }
                    )
                }
            }
        }
>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
    }
}
