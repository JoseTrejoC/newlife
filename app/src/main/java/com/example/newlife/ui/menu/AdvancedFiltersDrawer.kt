package com.example.newlife.ui.menu

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newlife.data.model.FilterOptions

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdvancedFiltersDrawer(
    initialFilters: FilterOptions,
    onApply: (FilterOptions) -> Unit,
    onReset: () -> Unit
) {
    var filters by remember { mutableStateOf(initialFilters) }

    ModalDrawerSheet(
        modifier = Modifier
            .width(240.dp)
            .fillMaxHeight(),
        drawerShape = RoundedCornerShape(topEnd = 16.dp, bottomEnd = 16.dp),
        drawerContainerColor = Color(0xFFFDFDFD)
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(bottom = 24.dp)
        ) {
            Text(
                text = "Filtros Avanzados",
                modifier = Modifier.padding(20.dp),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF3B3B3B)
            )
            Divider()

            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                FilterSection("Tamaño", listOf("Pequeño", "Mediano", "Grande"), filters.size) { newSelection ->
                    filters = filters.copy(size = newSelection)
                }
                FilterSection("Edad", listOf("Cachorro", "Joven", "Adulto"), filters.age) { newSelection ->
                    filters = filters.copy(age = newSelection)
                }
                FilterSection("Sexo", listOf("Macho", "Hembra"), filters.sex) { newSelection ->
                    filters = filters.copy(sex = newSelection)
                }
                FilterSection("Color", listOf("Blanco", "Negro", "Café", "Gris", "Manchado"), filters.color) { newSelection ->
                    filters = filters.copy(color = newSelection)
                }
                FilterSection("Ubicación", listOf("Cercano", "Mismo estado", "Nacional"), filters.location) { newSelection ->
                    filters = filters.copy(location = newSelection)
                }

                Spacer(modifier = Modifier.height(20.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(0.9f),
                    ) {
                        OutlinedButton(
                            onClick = {
                                filters = FilterOptions()
                                onReset()
                            },
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = Color(0xFFEB8069)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                        ) {
                            Text("Restablecer")
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = { onApply(filters) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFEB8069)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                        ) {
                            Text("Aplicar", color = Color.White)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun FilterSection(
    title: String,
    options: List<String>,
    selectedOptions: Set<String>,
    onSelectionChanged: (Set<String>) -> Unit
) {
    Column {
        Text(
            text = title,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF444444),
            modifier = Modifier.padding(vertical = 8.dp)
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            options.forEach { option ->
                val isSelected = selectedOptions.contains(option)
                FilterChip(
                    onClick = {
                        val newSelection = if (isSelected) {
                            selectedOptions - option
                        } else {
                            selectedOptions + option
                        }
                        onSelectionChanged(newSelection)
                    },
                    label = { Text(option) },
                    selected = isSelected,
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color(0xFFEB8069),
                        selectedLabelColor = Color.White,
                        containerColor = Color(0xFFEDEDED),
                        labelColor = Color(0xFF444444)
                    )
                )
            }
        }
    }
}
