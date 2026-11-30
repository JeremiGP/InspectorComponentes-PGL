package com.example.inspectorcomponentes.backend

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "componentes")
class Componente(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    var nombre: String,

    @Column(nullable = false)
    var categoria: String,

    var fabricante: String? = null,

    var estado: String = "ACTIVO",

    var notas: String? = null,

    @Column(nullable = false, updatable = false)
    val creadoEn: Instant = Instant.now()
)
