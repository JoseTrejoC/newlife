<<<<<<< HEAD
package com.example.newlife.ui.screen.recoverpassword
=======
 package com.example.newlife.ui.screen.recoverpassword
>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e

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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.shape.RoundedCornerShape
import com.example.newlife.R
<<<<<<< HEAD
=======
import com.example.newlife.ui.dialogs.ConfirmationDialog
>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
import com.example.newlife.ui.validation.validateRecoverPassword


@Composable
fun RecoverPasswordScreen(
    onOpenLoginClicked: () -> Unit
) {
<<<<<<< HEAD
    var email by remember { mutableStateOf("") }
=======
    var emailOrPhone by remember {mutableStateOf("")}
    var showDialog by remember { mutableStateOf(false) }
>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
    var emailError by remember { mutableStateOf<String?>(null) }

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
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = "Recuperación de contraseña",
                fontSize = 20.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 25.dp)
            )

            OutlinedTextField(
<<<<<<< HEAD
                value = email,
                onValueChange = { email = it },
                label = { Text("Correo electrónico") },
=======
                value = emailOrPhone,
                onValueChange = { emailOrPhone = it },
                label = { Text("Correo o teléfono") },
>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                isError = emailError != null,
                modifier = Modifier.fillMaxWidth()
            )
            if (emailError != null) {
                Text(emailError!!, color = Color.Red, fontSize = 12.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
<<<<<<< HEAD
                    val errors = validateRecoverPassword(email)
                    emailError = errors["emailError"]

                    if (errors.values.all { it == null }) {
                        // TODO: acción si todo está correcto
=======
                    val errors = validateRecoverPassword(emailOrPhone)
                    emailError = errors["emailError"]

                    if (errors.values.all { it == null }) {
                        showDialog = true
>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEB8069)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Recuperar contraseña", fontSize = 18.sp)
            }

<<<<<<< HEAD
=======
            if (showDialog){
                ConfirmationDialog(
                    message = "Se ha enviado un código de verificación a $emailOrPhone",
                    onDismiss = {showDialog = false},
                    title = "Código Enviado"
                )
            }

>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
            Spacer(modifier = Modifier.height(20.dp))
            Text("¿Ya tienes cuenta? Inicia sesión", color = Color(0xFF007AFF), fontSize = 14.sp, modifier = Modifier.clickable { onOpenLoginClicked() })
        }
    }
}
<<<<<<< HEAD
=======

>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
