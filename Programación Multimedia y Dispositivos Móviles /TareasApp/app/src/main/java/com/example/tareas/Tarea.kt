package com.example.tareas

data class Tarea(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val completada: Boolean,
    val fechaCreacion: Long // timestamp en milisegundos
)
