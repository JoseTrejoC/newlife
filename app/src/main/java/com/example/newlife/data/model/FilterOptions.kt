package com.example.newlife.data.model

data class FilterOptions(
    val size: Set<String> = emptySet(),
    val age: Set<String> = emptySet(),
    val sex: Set<String> = emptySet(),
    val color: Set<String> = emptySet(),
    val location: Set<String> = emptySet()
)
