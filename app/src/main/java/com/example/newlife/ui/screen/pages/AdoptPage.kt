package com.example.newlife.ui.screen.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newlife.R
import kotlinx.coroutines.launch

data class Pet(
    val name: String,
    val age: String,
    val breed: String,
    val category: String,
    val imageRes: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdoptScreen(
    onOpenProfile: () -> Unit,
    onOpenSettings: () -> Unit
) {
    var selectedFilter by remember { mutableStateOf("Todos") }
    var searchText by remember { mutableStateOf("") }
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val pets = listOf(
        Pet("Milo", "3 años", "Mestizo", "Perros", R.drawable.milo),
        Pet("Luna", "1 mes", "Poodle", "Perros", R.drawable.milo),
        Pet("Oreo", "3 semanas", "Munchkin", "Gatos", R.drawable.milo),
        Pet("Nala", "2 meses", "Siames", "Gatos", R.drawable.milo),
        Pet("Kira", "3 meses", "Hamster", "Roedores", R.drawable.milo),
        Pet("Toby", "1 año", "Golden Retriever", "Perros", R.drawable.milo),
        Pet("Mishi", "2 años", "Persa", "Gatos", R.drawable.milo)
    )

    val filteredPets = pets.filter {
        (selectedFilter == "Todos" || it.category == selectedFilter) &&
                (searchText.isEmpty() || it.name.contains(searchText, ignoreCase = true))
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerShape = RoundedCornerShape(topEnd = 16.dp, bottomEnd = 16.dp),
                drawerContainerColor = Color(0xFFF5F5F5)
            ) {
                Text(
                    text = "Filtros Avanzados",
                    modifier = Modifier.padding(20.dp),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Divider()

                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Tamaño:", fontWeight = FontWeight.SemiBold)
                    FilterOption("Pequeño")
                    FilterOption("Mediano")
                    FilterOption("Grande")

                    Spacer(modifier = Modifier.height(12.dp))

                    Text("Edad:", fontWeight = FontWeight.SemiBold)
                    FilterOption("Cachorro")
                    FilterOption("Joven")
                    FilterOption("Adulto")
                }
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF9F9FB))
                .statusBarsPadding()
                .padding(16.dp)
        ) {
            // --- HEADER ---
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

            Spacer(modifier = Modifier.height(16.dp))

            // --- SEARCH BAR ---
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    placeholder = { Text("Buscar mascota...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    shape = RoundedCornerShape(50),
                    singleLine = true,
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = {
                        if (drawerState.isClosed) scope.launch { drawerState.open() }
                        else scope.launch { drawerState.close() }
                    }
                ) {
                    Icon(Icons.Default.Menu, contentDescription = "Abrir filtros avanzados")
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // --- FILTERS ---
            val filters = listOf("Todos", "Perros", "Gatos", "Roedores")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(filters.size) { index ->
                    val filter = filters[index]
                    FilterChip(
                        selected = selectedFilter == filter,
                        onClick = { selectedFilter = filter },
                        label = { Text(filter) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // --- PET GRID ---
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(4.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredPets) { pet ->
                    PetCard(pet)
                }
            }
        }
    }
}

@Composable
fun FilterOption(label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Checkbox(checked = false, onCheckedChange = {})
        Text(label)
    }
}

@Composable
fun PetCard(pet: Pet) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = pet.imageRes),
                contentDescription = "Imagen de ${pet.name}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(8.dp))
            Text(pet.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(pet.age, fontSize = 13.sp, color = Color.Gray)
            Text(pet.breed, fontSize = 13.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}
