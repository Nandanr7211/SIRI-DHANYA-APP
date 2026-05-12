package com.siridhanyahub.domain.model

data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val favorites: List<String> = emptyList()
)
