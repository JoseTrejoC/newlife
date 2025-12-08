package com.example.newlife.ui.screen.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.shape.RoundedCornerShape
import com.example.newlife.R
import com.example.newlife.ui.validation.validateLogin


@Composable
fun LoginScreen(
    onOpenRecoverClicked: () -> Unit,
    onOpenRegisterClicked: () -> Unit,
    onOpenMainClicked: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var usernameError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDF6FE)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.gato_perro),
                contentDescription = "Logo NewLife",
                modifier = Modifier
                    .size(220.dp)
                    .padding(bottom = 4.dp)
            )

            Text(
                text = "NewLife",
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF5C442F),
                modifier = Modifier.padding(bottom = 25.dp)
            )

            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Usuario") },
                isError = usernameError != null,
                modifier = Modifier.fillMaxWidth()
            )
            if (usernameError != null) {
                Text(usernameError!!, color = Color.Red, fontSize = 12.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                isError = passwordError != null,
                modifier = Modifier.fillMaxWidth()
            )
            if (passwordError != null) {
                Text(passwordError!!, color = Color.Red, fontSize = 12.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val errors = validateLogin(username, password)
                    usernameError = errors["usernameError"]
                    passwordError = errors["passwordError"]

                    if (errors.values.all { it == null }) {
                        // TODO: acción si todo está correcto
                        onOpenMainClicked()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEB8069)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Iniciar Sesión", fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.height(14.dp))
            Text("¿Olvidaste tu contraseña?", color = Color.Gray, fontSize = 14.sp, modifier = Modifier.clickable { onOpenRecoverClicked() })
            Spacer(modifier = Modifier.height(10.dp))
            Text("¿No tienes cuenta? Crea una", color = Color(0xFF007AFF), fontSize = 14.sp, modifier = Modifier.clickable { onOpenRegisterClicked() })
        }
    }
}
