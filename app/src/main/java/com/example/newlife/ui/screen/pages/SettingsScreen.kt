package com.example.newlife.ui.screen.pages

<<<<<<< HEAD
=======
import androidx.compose.foundation.Image
>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
<<<<<<< HEAD
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
=======
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newlife.R
>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(onBack: () -> Unit) {
    val primaryColor = Color(0xFFEB8069)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
<<<<<<< HEAD
                    Text(
                        text = "Ajustes",
                        color = primaryColor,
                        fontWeight = FontWeight.Bold
                    )
=======
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_paw),
                            contentDescription = "Logo",
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Ajustes",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = Color(0xFF606060)
                        )
                    }
>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
                },
                navigationIcon = {
                    IconButton(onClick = { onBack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver",
<<<<<<< HEAD
                            tint = primaryColor
=======
                            tint = Color(0xFF606060)
>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            SettingsSectionTitle("General")

            SettingItem(
                icon = Icons.Default.Notifications,
                title = "Notificaciones",
                subtitle = "Activar o desactivar notificaciones",
                onClick = { /* TODO */ }
            )

            SettingItem(
                icon = Icons.Default.Palette,
                title = "Tema de la app",
                subtitle = "Claro / Oscuro",
                onClick = { /* TODO */ }
            )

            Divider(modifier = Modifier.padding(vertical = 8.dp))

            SettingsSectionTitle("Privacidad")

            SettingItem(
                icon = Icons.Default.PrivacyTip,
                title = "Política de privacidad",
                subtitle = "Ver cómo protegemos tus datos",
                onClick = { /* TODO */ }
            )

            SettingItem(
                icon = Icons.Default.Info,
                title = "Acerca de NewLife",
                subtitle = "Versión 1.0.0",
                onClick = { /* TODO */ }
            )
        }
    }
}

@Composable
fun SettingsSectionTitle(title: String) {
    Text(
        text = title,
        color = Color(0xFFEB8069),
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .padding(vertical = 8.dp)
            .fillMaxWidth()
    )
}

@Composable
fun SettingItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .background(Color(0xFFEB8069).copy(alpha = 0.1f), shape = RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = Color(0xFFEB8069)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column {
            Text(text = title, fontWeight = FontWeight.Bold, color = Color.Black)
            Text(text = subtitle, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
        }
    }
}
