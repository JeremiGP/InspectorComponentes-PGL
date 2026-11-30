package com.example.inspectorcomponentes.backend

import org.springframework.data.jpa.repository.JpaRepository

interface ComponenteRepository : JpaRepository<Componente, Long>
