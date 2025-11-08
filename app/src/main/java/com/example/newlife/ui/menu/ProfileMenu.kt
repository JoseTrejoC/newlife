package com.example.newlife.ui.menu

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ButtonDefaults.elevation
import com.example.newlife.R

@Composable
fun ProfileMenu(
    onOpenProfile: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier,
    imageRes: Int = R.drawable.profile_pic
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = modifier, contentAlignment = Alignment.TopEnd) {

        // 🔹 Animación sutil de color al hacer clic
        val interactionSource = remember { MutableInteractionSource() }
        val containerColor by animateColorAsState(
            if (expanded) Color(0xFFF9F9FB) else Color(0xFFF9F9FB),
            label = "profileButtonColor"
        )

        Surface(
            modifier = Modifier
                .size(50.dp)
                .shadow(4.dp, CircleShape) // sombra suave
                .clip(CircleShape)
                .clickable(
                    interactionSource = interactionSource,
                    indication = null
                ) { expanded = !expanded },
            color = containerColor
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = "Foto de perfil",
                contentScale = ContentScale.Crop,
                modifier = Modifier.clip(CircleShape)
            )
        }

        // 🔹 Menú desplegable estilizado
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .shadow(5.dp, RoundedCornerShape(5.dp))
                .padding(1.dp)
                .background(color = Color(0xFFF9F9FB))
                .height(height = 130.dp)
                .width(width = 130.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            MenuItem(
                text = "Perfil",
                icon = Icons.Default.Person,
                onClick = {
                    expanded = false
                    onOpenProfile()
                }
            )
            MenuItem(
                text = "Ajustes",
                icon = Icons.Default.Settings,
                onClick = {
                    expanded = false
                    onOpenSettings()
                }
            )
        }
    }
}

// 🔸 Composable auxiliar para los ítems del menú
@Composable
private fun MenuItem(
    text: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    DropdownMenuItem(
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = text,
                tint = Color(0xFFEB8069) // color de acento
            )
        },
        text = {
            Text(
                text = text,
                color = Color(0xFF3B3B3B),
                style = MaterialTheme.typography.bodyMedium
            )
        },
        onClick = onClick
    )
}
