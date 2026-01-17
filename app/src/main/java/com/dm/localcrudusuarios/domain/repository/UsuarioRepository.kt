package com.dm.localcrudusuarios.domain.repository

import com.dm.localcrudusuarios.domain.model.UsuarioModel
import kotlinx.coroutines.flow.Flow

interface UsuarioRepository {

    fun getUsuario(): Flow<List<UsuarioModel>>

    fun getUsuarioById(id: Int): Flow<UsuarioModel>

    fun getUsuarioByFilter(filter: String): Flow<List<UsuarioModel>>

    suspend fun insertUsuario(usuarioModel: UsuarioModel)

    suspend fun deleteUsuario(id: Int)

    suspend fun updateUsuario(usuarioModel: UsuarioModel)
}