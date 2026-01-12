package com.dm.localcrudusuarios.domain.usecase

import com.dm.localcrudusuarios.domain.model.UsuarioModel
import com.dm.localcrudusuarios.domain.repository.UsuarioRepository

class GetByIdUseCase(
    private val repository: UsuarioRepository
) {
    suspend operator fun invoke(id: Int) : UsuarioModel {
        return repository.getUsuarioById(id)
    }
}