package com.example.newlife.data.model

import androidx.annotation.DrawableRes

data class Pet(
    val id: Int,
    val name: String,
    val age: Int,
    val breed: String,
    val category: String,
    val description: String,
    @DrawableRes val image: Int,
    val size: String, // Pequeño, Mediano, Grande
    val sex: String, // Macho, Hembra
    val ageCategory: String, // Cachorro, Joven, Adulto
    val color: String,
    val location: String
)
