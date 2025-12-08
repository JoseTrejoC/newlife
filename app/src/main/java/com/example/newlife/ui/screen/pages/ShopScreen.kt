package com.example.newlife.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
        // 🔹 Encabezado
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "NewLife",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFEB8069)
            )

            var expanded by remember { mutableStateOf(false) }

            Box {
                Surface(
                    modifier = Modifier
                        .size(36.dp)
                        .clickable { expanded = true },
                    color = Color.LightGray,
                    shape = CircleShape
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.profile_pic),
                        contentDescription = "Foto de perfil",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Perfil") },
                        onClick = {
                            expanded = false
                            onOpenProfile()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Ajustes") },
                        onClick = {
                            expanded = false
                            onOpenSettings()
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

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

        // 🔹 Filtros (selección múltiple con contorno y scroll horizontal)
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
                        selectedFilters = if (isSelected) {
                            selectedFilters - filter
                        } else {
                            selectedFilters + filter
                        }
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
                .fillMaxSize()
                .padding(top = 8.dp)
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
    val scale by animateFloatAsState(if (isPressed) 1.08f else 1f)
    val bgColor by animateColorAsState(if (isPressed) Color(0xFFDCDCDC) else Color(0xFFEAEAEA))

    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .fillMaxWidth()
            .height(190.dp)
            .scale(scale)
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        isPressed = true
                        tryAwaitRelease()
                        isPressed = false
                    }
                )
            }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
        ) {
            Image(
                painter = painterResource(id = producto.imagenRes),
                contentDescription = producto.nombre,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFF5EFF7))
                .padding(horizontal = 10.dp, vertical = 6.dp)
        ) {
            Text(
                text = producto.nombre,
                fontSize = 13.sp,
                lineHeight = 14.sp
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = producto.precio,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = Color.Black
            )
        }
    }
}

data class Producto(
    val nombre: String,
    val precio: String,
    val imagenRes: Int
)