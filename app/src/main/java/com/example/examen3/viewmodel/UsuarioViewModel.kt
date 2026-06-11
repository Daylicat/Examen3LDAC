package com.example.examen3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen3.model.Usuario
import com.example.examen3.repositories.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class UsuarioViewModel(private val repository: UsuarioRepository) : ViewModel() {

    private val _usuarios = MutableStateFlow<List<Usuario>>(emptyList())
    val usuarios = _usuarios
    fun cargarUsuarios() {
        viewModelScope.launch{
            _usuarios.value= repository.getAllUsuarios()
        }
    }
    fun agregarUsuarios(usuario: Usuario) {
        viewModelScope.launch {
            repository.addUsuario(usuario)
        }
    }
}