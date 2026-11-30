package com.example.inspectorcomponentes.backend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@SpringBootApplication
class InspectorBackendApplication

fun main(args: Array<String>) {
    runApplication<InspectorBackendApplication>(*args)
}

@RestController
@RequestMapping("/api")
class HealthController {

    @GetMapping("/health")
    fun health(): Map<String, String> = mapOf(
        "status" to "ok",
        "service" to "inspector-componentes-api"
    )
}
