package com.example.appproyecto.models

data class Juego(
    val nombre: String,
    val descripcion: String,
    val precio: Double, // S/ soles

// ← Esta propiedad indica si el juego está marcado
    var seleccionado: Boolean = false
)
