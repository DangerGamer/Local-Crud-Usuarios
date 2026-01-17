package com.dm.localcrudusuarios.data.repository

import com.dm.localcrudusuarios.data.local.dao.UsuarioDao
import com.dm.localcrudusuarios.data.local.entity.mappers.toDomain
import com.dm.localcrudusuarios.data.local.entity.mappers.toEntity
import com.dm.localcrudusuarios.domain.model.UsuarioModel
import com.dm.localcrudusuarios.domain.repository.UsuarioRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UsuarioRepositoryImplementation(
    private val usuarioDao: UsuarioDao
) : UsuarioRepository {
    override fun getUsuario(): Flow<List<UsuarioModel>> = usuarioDao.getUsuarios().map {
        list -> list.map { it.toDomain()}
    }

    override fun getUsuarioById(id: Int): Flow<UsuarioModel> {
        return usuarioDao.getUsuarioById(id).map { it.toDomain() }
    }

    override fun getUsuarioByFilter(filter: String): Flow<List<UsuarioModel>>  = usuarioDao.getUsuariosByFilter(filter).map{
        list -> list.map { it.toDomain() }
    }

    override suspend fun insertUsuario(usuarioModel: UsuarioModel) {
       usuarioDao.insetUsuario(usuarioModel.toEntity())
    }

    override suspend fun deleteUsuario(id: Int) {
        usuarioDao.deleteUsuario(id)
    }

    override suspend fun updateUsuario(usuarioModel: UsuarioModel) {
        usuarioDao.updateUsuario(usuarioModel.toEntity())
    }
}