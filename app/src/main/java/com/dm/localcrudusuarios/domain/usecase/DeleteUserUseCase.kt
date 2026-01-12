package com.dm.localcrudusuarios.domain.usecase

import com.dm.localcrudusuarios.domain.repository.UsuarioRepository

class DeleteUserUseCase(
    private val repository: UsuarioRepository
) {
    suspend operator fun invoke(id: Int?){
        requireNotNull(id){ "No se envio codigo de usuario" }
        repository.deleteUsuario(id)
    }
}