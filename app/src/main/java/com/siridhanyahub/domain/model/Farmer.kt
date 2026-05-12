package com.siridhanyahub.domain.model

data class Farmer(
    val id: String = "",
    val name: String = "",
    val district: String = "",
    val phone: String = "",
    val products: List<String> = emptyList(),
    val imageUrl: String = ""
)
