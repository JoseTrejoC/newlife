package com.example.newlife.ui.screen.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newlife.ui.dialogs.ConfirmationDialog
import com.example.newlife.ui.header.AppHeader
import com.example.newlife.ui.validation.validateOffer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OfferScreen(
    onOpenProfile: () -> Unit,
    onOpenSettings: () -> Unit
) {
    var petName by remember { mutableStateOf("") }
    var petAge by remember { mutableStateOf("") }
    var petBreed by remember { mutableStateOf("") }
    var petDescription by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Perro") }
    var photoAdded by remember { mutableStateOf(false) }

    var petNameError by remember { mutableStateOf<String?>(null) }
    var petAgeError by remember { mutableStateOf<String?>(null) }
    var petBreedError by remember { mutableStateOf<String?>(null) }
    var showDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F9FB))
            .statusBarsPadding()
            .padding(horizontal = 16.dp)
    ) {
        // --- HEADER (no se desplaza) ---
        AppHeader(
            onOpenProfile = onOpenProfile,
            onOpenSettings = onOpenSettings
        )

        Spacer(modifier = Modifier.height(16.dp))

        // --- CONTENIDO PRINCIPAL SCROLLEABLE ---
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(bottom = 70.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = "Dar en adopción",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF3B3B3B)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // ---------- PHOTO UPLOAD ----------
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFFEDEDED)),
                contentAlignment = Alignment.Center
            ) {
                if (!photoAdded) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Default.AddAPhoto,
                            contentDescription = null,
                            tint = Color(0xFFEB8069),
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "Subir foto de tu mascota",
                            color = Color.Gray,
                            fontSize = 14.sp
                        )
                    }
                } else {
                    Text(
                        "Foto agregada correctamente",
                        color = Color(0xFF4CAF50),
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ---------- INPUT FIELDS ----------
            OutlinedTextField(
                value = petName,
                onValueChange = { petName = it },
                label = { Text("Nombre de la mascota") },
                leadingIcon = { Icon(Icons.Default.Pets, contentDescription = null) },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                isError = petNameError != null
            )
            if (petNameError != null) {
                Text(petNameError!!, color = Color.Red, fontSize = 12.sp)
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = petAge,
                onValueChange = { petAge = it },
                label = { Text("Edad") },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                isError = petAgeError != null
            )
            if (petAgeError != null) {
                Text(petAgeError!!, color = Color.Red, fontSize = 12.sp)
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = petBreed,
                onValueChange = { petBreed = it },
                label = { Text("Raza") },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                isError = petBreedError != null
            )
            if (petBreedError != null) {
                Text(petBreedError!!, color = Color.Red, fontSize = 12.sp)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ---------- CATEGORY SELECTOR ----------
            Text("Categoría", fontWeight = FontWeight.SemiBold, color = Color(0xFF444444))
            Spacer(modifier = Modifier.height(6.dp))
            val categories = listOf("Perro", "Gato", "Roedor", "Otro")
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                categories.forEach { category ->
                    val isSelected = selectedCategory == category
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedCategory = category },
                        label = { Text(category) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFFEB8069),
                            selectedLabelColor = Color.White,
                            containerColor = Color(0xFFEDEDED),
                            labelColor = Color(0xFF444444)
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = petDescription,
                onValueChange = { petDescription = it },
                label = { Text("Descripción (opcional)") },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // ---------- SUBMIT BUTTON ----------
            Button(
                onClick = {
                    val errors = validateOffer(petName, petAge, petBreed)
                    petNameError = errors["petNameError"]
                    petAgeError = errors["petAgeError"]
                    petBreedError = errors["petBreedError"]

                    if (errors.values.all { it == null }) {
                        showDialog = true
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEB8069)),
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Publicar mascota", fontSize = 16.sp, color = Color.White)
            }

            if (showDialog) {
                ConfirmationDialog(
                    title = "¡Mascota publicada!",
                    message = "Tu mascota ha sido publicada para adopción. ¡Gracias por darle una nueva vida!",
                    onDismiss = { showDialog = false }
                )
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}
