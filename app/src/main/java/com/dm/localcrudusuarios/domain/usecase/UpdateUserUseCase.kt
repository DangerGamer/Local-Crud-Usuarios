package com.dm.localcrudusuarios.domain.usecase

import com.dm.localcrudusuarios.domain.model.UsuarioModel
import com.dm.localcrudusuarios.domain.repository.UsuarioRepository

class UpdateUserUseCase(
    private val repository: UsuarioRepository
) {
    suspend operator fun invoke(usuarioModel: UsuarioModel){
        repository.updateUsuario(usuarioModel)
    }
}