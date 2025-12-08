package com.example.newlife.ui.screen.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newlife.R

data class AdoptionRequest(
    val name: String,
    val date: String,
    val status: RequestStatus
)

enum class RequestStatus {
    ACCEPTED, REJECTED, PENDING
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RequestsScreen(
    onOpenSettings: () -> Unit,
    onBack: () -> Unit,
    onOpenProfile: () -> Unit,
) {
    val primaryColor = Color(0xFFEB8069)

    val requests = remember {
        mutableStateListOf(
            AdoptionRequest("LUNA", "25/09/2025", RequestStatus.ACCEPTED),
            AdoptionRequest("MILO", "10/08/2025", RequestStatus.PENDING),
            AdoptionRequest("ROCKY", "05/09/2025", RequestStatus.REJECTED)
        )
    }

    val statusBarPadding = WindowInsets.statusBars.asPaddingValues()

    Scaffold(containerColor = Color.White) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(innerPadding)
                .padding(top = statusBarPadding.calculateTopPadding())
        ) {
            // --- Top bar personalizada ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { onBack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver",
                            tint = primaryColor
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Image(
                        painter = painterResource(id = R.drawable.ic_paw),
                        contentDescription = "Logo",
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "NewLife",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = primaryColor
                    )
                }

                // --- Foto de perfil con menú desplegable ---
                var expanded by remember { mutableStateOf(false) }

                Box {
                    Surface(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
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

            // --- Barra de búsqueda con ícono ---
            OutlinedTextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Buscar") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Buscar"
                    )
                },
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // --- Título ---
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "Solicitudes",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.Black,
                    textAlign = TextAlign.Center
                )
                Divider(
                    color = Color.LightGray,
                    thickness = 1.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // --- Lista con deslizamiento a la izquierda ---
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(requests, key = { it.name }) { request ->
                    var offsetX by remember { mutableStateOf(0f) }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .pointerInput(Unit) {
                                detectHorizontalDragGestures { _, dragAmount ->
                                    offsetX += dragAmount
                                    if (offsetX > 0f) offsetX = 0f // Solo izquierda
                                    if (offsetX < -950f) {
                                        requests.remove(request)
                                        offsetX = 0f
                                    }
                                }
                            }
                    ) {
                        if (offsetX < -200f) {
                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                                    .background(Color(0xFFFF5252)),
                                contentAlignment = Alignment.CenterEnd
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Eliminar",
                                    tint = Color.White,
                                    modifier = Modifier.padding(end = 20.dp)
                                )
                            }
                        }

                        Box(
                            modifier = Modifier.offset { IntOffset(offsetX.toInt(), 0) }
                        ) {
                            RequestCard(request)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RequestCard(request: AdoptionRequest) {
    val (statusColor, statusText, statusIcon) = when (request.status) {
        RequestStatus.ACCEPTED -> Triple(Color(0xFF4CAF50), "Aceptada", Icons.Default.CheckCircle)
        RequestStatus.REJECTED -> Triple(Color(0xFFF44336), "Rechazada", Icons.Default.Cancel)
        RequestStatus.PENDING -> Triple(Color(0xFFFFA726), "Pendiente", Icons.Default.HourglassEmpty)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFDFDFD)),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(request.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(request.date, color = Color.Gray, fontSize = 13.sp)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = statusIcon,
                    contentDescription = statusText,
                    tint = statusColor,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = statusText,
                    color = statusColor,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    textAlign = TextAlign.End
                )
            }
        }
    }
}
