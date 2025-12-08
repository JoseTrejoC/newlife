package com.example.newlife.ui.validation

// --- Validaciones individuales ---
fun validateUsername(username: String): String? {
    return when {
        username.isBlank() -> "El usuario no puede estar vacío"
        username.length < 3 -> "Debe tener al menos 3 caracteres"
        else -> null
    }
}

fun validateEmail(email: String): String? {
    val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")
    return when {
        email.isBlank() -> "El correo no puede estar vacío"
        !email.matches(emailRegex) -> "Formato de correo inválido"
        else -> null
    }
}

fun validatePassword(password: String): String? {
    return when {
        password.isBlank() -> "La contraseña no puede estar vacía"
        password.length < 6 -> "Debe tener al menos 6 caracteres"
        else -> null
    }
}

// --- Validaciones por formulario ---
fun validateRegister(username: String, email: String, password: String): Map<String, String?> {
    return mapOf(
        "usernameError" to validateUsername(username),
        "emailError" to validateEmail(email),
        "passwordError" to validatePassword(password)
    )
}

fun validateLogin(username: String, password: String): Map<String, String?> {
    return mapOf(
        "usernameError" to validateUsername(username),
        "passwordError" to validatePassword(password)
    )
}

fun validateRecoverPassword(email: String): Map<String, String?> {
    return mapOf("emailError" to validateEmail(email))
}
