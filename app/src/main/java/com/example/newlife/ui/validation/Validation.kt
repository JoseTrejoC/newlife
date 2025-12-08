package com.example.newlife.ui.validation

<<<<<<< HEAD
=======
import android.R

>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
// --- Validaciones individuales ---
fun validateUsername(username: String): String? {
    return when {
        username.isBlank() -> "El usuario no puede estar vacío"
        username.length < 3 -> "Debe tener al menos 3 caracteres"
        else -> null
    }
}

fun validateEmail(email: String): String? {
<<<<<<< HEAD
    val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")
    return when {
        email.isBlank() -> "El correo no puede estar vacío"
        !email.matches(emailRegex) -> "Formato de correo inválido"
=======
    // Expresión que acepta correos o números de teléfono de 10 dígitos
    // FIX: Escaped backslashes for regex
    val emailRegex = Regex("^(?:[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}|\\d{10})$")
    val cleanEmail = email.trim() // elimina espacios en blanco al inicio y final

    return when {
        cleanEmail.isBlank() -> "El correo o teléfono no puede estar vacío"
        !cleanEmail.matches(emailRegex) -> "Formato de correo o teléfono inválido"
>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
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

<<<<<<< HEAD
=======
fun validatePetName(petName: String): String? {
    return when {
        petName.isBlank() -> "El nombre no puede estar vacío"
        petName.length < 2 -> "Debe tener al menos 2 caracteres"
        else -> null
    }
}

fun validatePetAge(petAge: String): String? {
    val age = petAge.toIntOrNull()
    return when {
        petAge.isBlank() -> "La edad no puede estar vacía"
        age == null -> "La edad debe ser un número"
        age < 0 || age > 30 -> "La edad debe ser entre 0 y 30 años"
        else -> null
    }
}

fun validatePetBreed(petBreed: String): String? {
    return when {
        petBreed.isBlank() -> "La raza no puede estar vacía"
        else -> null
    }
}


>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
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
<<<<<<< HEAD
=======

fun validateOffer(petName: String, petAge: String, petBreed: String): Map<String, String?> {
    return mapOf(
        "petNameError" to validatePetName(petName),
        "petAgeError" to validatePetAge(petAge),
        "petBreedError" to validatePetBreed(petBreed)
    )
}
>>>>>>> 9fa0860b3291c6bfa8164b91987979b6e8d61c8e
