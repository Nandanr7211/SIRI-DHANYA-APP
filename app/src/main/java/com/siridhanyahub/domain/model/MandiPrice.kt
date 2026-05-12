package com.siridhanyahub.domain.model

data class MandiPrice(
    val id: String = "",
    val milletName: String = "",
    val city: String = "",
    val price: Double = 0.0,
    val trend: String = "stable", // "up", "down", "stable"
    val lastUpdated: Long = System.currentTimeMillis()
)
