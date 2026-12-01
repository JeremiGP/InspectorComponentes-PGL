package com.example.inspectorcomponentes.data.remote

import com.example.inspectorcomponentes.data.model.ComponenteDto
import com.example.inspectorcomponentes.data.model.CrearComponenteRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ComponenteApiService {
    @GET("componentes")
    suspend fun obtenerComponentes(): List<ComponenteDto>

    @POST("componentes")
    suspend fun crearComponente(@Body request: CrearComponenteRequest): ComponenteDto
}
