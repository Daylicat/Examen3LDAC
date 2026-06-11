package com.example.examen3.repositories

import com.example.examen3.dao.UsuarioDao
import com.example.examen3.model.Usuario

class UsuarioRepository(private val usuarioDao: UsuarioDao) {
    suspend fun addUsuario(usuario: Usuario) = usuarioDao.insertarUsuario(usuario)
    suspend fun getAllUsuarios() = usuarioDao.obtenerUsuarios()

}