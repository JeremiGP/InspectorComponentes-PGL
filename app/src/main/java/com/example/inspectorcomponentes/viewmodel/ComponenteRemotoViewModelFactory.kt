package com.example.inspectorcomponentes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.inspectorcomponentes.data.repository.ComponenteRepository

class ComponenteRemotoViewModelFactory(
    private val repository: ComponenteRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ComponenteRemotoViewModel::class.java)) {
            return ComponenteRemotoViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
