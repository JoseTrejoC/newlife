package com.example.newlife.ui.screen.pages

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newlife.R
import com.example.newlife.ui.header.AppHeader
import com.example.newlife.ui.menu.ProfileMenu

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopPage(
    onOpenProfile: () -> Unit,
    onOpenSettings: () -> Unit,
    onBack: () -> Unit
) {
    var selectedFilters by remember { mutableStateOf(setOf<String>()) }
    var searchText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFEFE))
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        AppHeader(
            onOpenProfile = onOpenProfile,
            onOpenSettings = onOpenSettings
        )
        Spacer(modifier = Modifier.height(16.dp))


        // 🔹 Barra de búsqueda
        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            placeholder = { Text("Buscar") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(24.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = Color(0xFFBEBEBE),
                unfocusedBorderColor = Color(0xFFBEBEBE)
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 Filtros
        val filters = listOf("Comida", "Ropa", "Juguetes", "Accesorios", "Salud", "Aseo", "Otros")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            filters.forEach { filter ->
                val isSelected = selectedFilters.contains(filter)
                FilterChipShop(
                    text = filter,
                    selected = isSelected,
                    onClick = {
                        selectedFilters =
                            if (isSelected) selectedFilters - filter else selectedFilters + filter
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 Productos
        val productos = listOf(
            Producto("Comida para Gato - 2.5kg", "$200", R.drawable.comida_gato),
            Producto("Set de Ropa para perro", "$340", R.drawable.ropa_perro),
            Producto("Pelota", "$200", R.drawable.pelota),
            Producto("Hueso", "$190", R.drawable.hueso),
            Producto("Torre Rascadora", "$450", R.drawable.torre_gato),
            Producto("Comida para peces - 1kg", "$140", R.drawable.comida_peces),
            Producto("Pecera", "$350", R.drawable.pecera),
            Producto("Collar", "$120", R.drawable.collar)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize(),
            contentPadding = PaddingValues(
                top = 4.dp,
                bottom = 90.dp // 👈 espacio suficiente para el BottomNavigation
            ),
        ) {
            items(productos) { producto ->
                ProductCardShop(producto)
            }
        }
    }
}
@Composable
fun FilterChipShop(text: String, selected: Boolean, onClick: () -> Unit) {
    val borderColor by animateColorAsState(
        if (selected) Color(0xFFEB8069) else Color(0xFFBEBEBE)
    )
    val backgroundColor by animateColorAsState(
        if (selected) Color(0xFFFFEAE4) else Color.White
    )
    val contentColor by animateColorAsState(
        if (selected) Color(0xFFEB8069) else Color.Black
    )

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(24.dp))
            .background(backgroundColor)
            .clickable { onClick() }
            .border(1.5.dp, borderColor, RoundedCornerShape(24.dp))
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            color = contentColor,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}

@Composable
fun ProductCardShop(producto: Producto) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (isPressed) 0.97f else 1f)
    val elevation by animateFloatAsState(if (isPressed) 2f else 6f)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .scale(scale)
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        isPressed = true
                        tryAwaitRelease()
                        isPressed = false
                    }
                )
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = elevation.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = producto.imagenRes),
                contentDescription = producto.nombre,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Text(
                    text = producto.nombre,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF3B3B3B)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = producto.precio,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = Color(0xFFEB8069)
                )
            }
        }
    }
}

data class Producto(
    val nombre: String,
    val precio: String,
    val imagenRes: Int
)
