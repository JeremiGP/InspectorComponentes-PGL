package com.example.inspectorcomponentes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inspectorcomponentes.data.model.CrearComponenteRequest
import com.example.inspectorcomponentes.data.repository.ComponenteRepository
import com.example.inspectorcomponentes.viewmodel.state.ComponenteRemotoUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ComponenteRemotoViewModel(
    private val repository: ComponenteRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ComponenteRemotoUiState())
    val uiState: StateFlow<ComponenteRemotoUiState> = _uiState.asStateFlow()

    init {
        cargarComponentes()
    }

    fun cargarComponentes() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null, mensajeEstado = null)

            repository.listarComponentes().fold(
                onSuccess = { lista ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        componentes = lista,
                        error = null
                    )
                },
                onFailure = { excepcion ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = excepcion.message ?: "Error al obtener componentes remotos"
                    )
                }
            )
        }
    }

    fun crearComponente(request: CrearComponenteRequest) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null, mensajeEstado = null)

            repository.crearComponente(request).fold(
                onSuccess = { _ ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        mensajeEstado = "Componente creado correctamente"
                    )
                    cargarComponentes() // Recargar lista al crear
                },
                onFailure = { excepcion ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = excepcion.message ?: "Error al crear componente remoto"
                    )
                }
            )
        }
    }
}
