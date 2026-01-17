package com.dm.localcrudusuarios.domain.usecase

import com.dm.localcrudusuarios.domain.repository.CitaRepository

class DeleteCitaUseCase(
    private val repository: CitaRepository
) {
    suspend operator fun invoke(id: Int){
        requireNotNull(id){"No se envio id de cita"}
        repository.deleteCita(id)
    }
}