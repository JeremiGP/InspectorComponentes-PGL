package com.example.inspectorcomponentes.backend

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/componentes")
class ComponenteController(
    private val repository: ComponenteRepository
) {
    @GetMapping
    fun listar(): List<Componente> = repository.findAll()

    @GetMapping("/{id}")
    fun obtenerPorId(@PathVariable id: Long): ResponseEntity<Componente> =
        repository.findById(id)
            .map { ResponseEntity.ok(it) }
            .orElse(ResponseEntity.notFound().build())

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun crear(@RequestBody request: ComponenteRequest): Componente =
        repository.save(
            Componente(
                nombre = request.nombre.trim(),
                categoria = request.categoria.trim(),
                fabricante = request.fabricante?.trim(),
                estado = request.estado?.trim() ?: "ACTIVO",
                notas = request.notas?.trim()
            )
        )

    @PutMapping("/{id}")
    fun actualizar(
        @PathVariable id: Long,
        @RequestBody request: ComponenteRequest
    ): ResponseEntity<Componente> {
        val existente = repository.findById(id).orElse(null)
            ?: return ResponseEntity.notFound().build()

        existente.nombre = request.nombre.trim()
        existente.categoria = request.categoria.trim()
        existente.fabricante = request.fabricante?.trim()
        request.estado?.let { existente.estado = it.trim() }
        existente.notas = request.notas?.trim()

        return ResponseEntity.ok(repository.save(existente))
    }

    @DeleteMapping("/{id}")
    fun eliminar(@PathVariable id: Long): ResponseEntity<Void> {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build()
        repository.deleteById(id)
        return ResponseEntity.noContent().build()
    }
}

data class ComponenteRequest(
    val nombre: String,
    val categoria: String,
    val fabricante: String? = null,
    val estado: String? = null,
    val notas: String? = null
)
