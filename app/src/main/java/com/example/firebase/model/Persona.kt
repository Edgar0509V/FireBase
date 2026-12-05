package com.example.firebase.model

data class Persona(
    val id: String? = null,
    val nombre: String = "",
    val edad: Int = 0
)

data class FirebaseResponse(
    val name: String
)
