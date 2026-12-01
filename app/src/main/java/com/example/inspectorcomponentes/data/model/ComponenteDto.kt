package com.example.inspectorcomponentes.data.model

data class ComponenteDto(
    val id: Long? = null,
    val nombre: String,
    val categoria: String,
    val fabricante: String? = null,
    val estado: String = "ACTIVO",
    val notas: String? = null,
    val creadoEn: String? = null
)

data class CrearComponenteRequest(
    val nombre: String,
    val categoria: String,
    val fabricante: String? = null,
    val estado: String = "ACTIVO",
    val notas: String? = null
)
