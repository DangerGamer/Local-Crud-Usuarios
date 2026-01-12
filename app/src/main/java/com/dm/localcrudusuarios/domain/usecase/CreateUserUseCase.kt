package com.dm.localcrudusuarios.domain.usecase

import com.dm.localcrudusuarios.domain.model.UsuarioModel
import com.dm.localcrudusuarios.domain.repository.UsuarioRepository

class CreateUserUseCase(
    private val repository: UsuarioRepository
) {
    suspend operator fun invoke(usuarioModel: UsuarioModel){
        repository.insertUsuario(usuarioModel)
    }
}