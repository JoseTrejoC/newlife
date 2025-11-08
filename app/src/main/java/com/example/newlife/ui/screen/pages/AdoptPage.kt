package com.example.newlife.ui.screen.pages

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterAlt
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
import com.example.newlife.data.model.FilterOptions
import com.example.newlife.data.model.Pet
import com.example.newlife.ui.header.AppHeader
import com.example.newlife.ui.menu.AdvancedFiltersDrawer
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdoptPage(
    pets: List<Pet>,
    onPetClick: (Pet) -> Unit,
    onOpenProfile: () -> Unit,
    onOpenSettings: () -> Unit
) {
    var selectedCategories by remember { mutableStateOf(setOf<String>()) }
    var searchText by remember { mutableStateOf("") }
    var advancedFilters by remember { mutableStateOf(FilterOptions()) }
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val filteredPets = pets.filter { pet ->
        val categoryMatch = selectedCategories.isEmpty() || selectedCategories.contains("Todos") || selectedCategories.contains(pet.category)
        val searchMatch = searchText.isEmpty() || pet.name.contains(searchText, ignoreCase = true)
        val ageMatch = advancedFilters.age.isEmpty() || advancedFilters.age.any { it.equals(pet.ageCategory, ignoreCase = true) }
        val sizeMatch = advancedFilters.size.isEmpty() || advancedFilters.size.any { it.equals(pet.size, ignoreCase = true) }
        val sexMatch = advancedFilters.sex.isEmpty() || advancedFilters.sex.any { it.equals(pet.sex, ignoreCase = true) }

        categoryMatch && searchMatch && ageMatch && sizeMatch && sexMatch
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            AdvancedFiltersDrawer(
                initialFilters = advancedFilters,
                onApply = { filters ->
                    advancedFilters = filters
                    scope.launch { drawerState.close() }
                },
                onReset = {
                    advancedFilters = FilterOptions()
                }
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF9F9FB))
                .statusBarsPadding()
                .padding(16.dp)
        ) {
            AppHeader(
                onOpenProfile = onOpenProfile,
                onOpenSettings = onOpenSettings
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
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
                    onClick = { scope.launch { drawerState.open() } }
                ) {
                    Icon(Icons.Default.FilterAlt, contentDescription = "Abrir filtros avanzados")
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            val filters = listOf("Todos", "Perros", "Gatos", "Roedores")
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                filters.forEach { filter ->
                    val isSelected = selectedCategories.contains(filter)
                    FilterChip(
                        label = { Text(filter) },
                        selected = isSelected,
                        onClick = {
                            selectedCategories = if (isSelected) selectedCategories - filter else selectedCategories + filter
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFFEB8069),
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(
                    start = 4.dp,
                    end = 4.dp,
                    top = 4.dp,
                    bottom = 90.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredPets) { pet ->
                    PetCard(pet = pet, onClick = { onPetClick(pet) })
                }
            }
        }
    }
}

@Composable
fun PetCard(pet: Pet, onClick: () -> Unit) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (isPressed) 0.97f else 1f)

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
                    },
                    onTap = { onClick() }
                )
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = pet.image),
                contentDescription = "Imagen de ${pet.name}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = pet.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color(0xFF3B3B3B)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text("${pet.age} años", fontSize = 13.sp, color = Color.Gray)
                Text(pet.breed, fontSize = 13.sp, color = Color.Gray)
            }
        }
    }
}
