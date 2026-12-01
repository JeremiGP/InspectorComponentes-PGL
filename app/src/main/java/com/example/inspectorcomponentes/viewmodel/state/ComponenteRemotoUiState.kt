package com.example.inspectorcomponentes.viewmodel.state

import com.example.inspectorcomponentes.data.model.ComponenteDto

data class ComponenteRemotoUiState(
    val isLoading: Boolean = false,
    val componentes: List<ComponenteDto> = emptyList(),
    val error: String? = null,
    val mensajeEstado: String? = null
)
