package com.dm.localcrudusuarios.domain.usecase

import com.dm.localcrudusuarios.domain.model.CitaModel
import com.dm.localcrudusuarios.domain.repository.CitaRepository

class UpdateCitaUseCase(
    private val repository: CitaRepository
) {
    suspend operator fun invoke(citaModel: CitaModel){
        repository.updateCita(citaModel)
    }
}