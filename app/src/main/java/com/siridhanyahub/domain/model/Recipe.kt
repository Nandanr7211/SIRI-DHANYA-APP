package com.siridhanyahub.domain.model

data class Recipe(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val ingredients: List<String> = emptyList(),
    val steps: List<String> = emptyList(),
    val imageUrl: String = "",
    val nutritionInfo: String = ""
)
