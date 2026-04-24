package com.example.serviciorest.model

import retrofit2.http.GET

interface ApiService {

    @GET("users")
    suspend fun obtenerUsuarios(): List<Usuario>
}