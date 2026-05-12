package com.siridhanyahub.domain.model

data class Millet(
    val id: String,
    val name: String,
    val scientificName: String,
    val description: String,
    val imageUrl: String,
    val benefits: List<String>
)
