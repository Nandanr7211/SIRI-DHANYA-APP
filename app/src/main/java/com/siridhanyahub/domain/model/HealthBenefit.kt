package com.siridhanyahub.domain.model

data class HealthBenefit(
    val id: String = "",
    val milletName: String = "",
    val benefits: List<String> = emptyList(),
    val imageUrl: String = ""
)
