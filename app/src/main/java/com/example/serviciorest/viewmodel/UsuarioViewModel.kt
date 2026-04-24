package com.example.serviciorest.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.serviciorest.model.Usuario
import kotlinx.coroutines.launch

class UsuarioViewModel : ViewModel() {

    var listaUsuarios = mutableStateOf<List<Usuario>>(emptyList())

    init {
        cargarUsuarios()
    }

    private fun cargarUsuarios() {
        viewModelScope.launch {
            try {
                listaUsuarios.value = RetrofitInstance.api.obtenerUsuarios()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}