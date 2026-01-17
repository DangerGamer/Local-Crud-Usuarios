package com.dm.localcrudusuarios.domain.usecase

import com.dm.localcrudusuarios.domain.model.CitaModel
import com.dm.localcrudusuarios.domain.repository.CitaRepository
import kotlinx.coroutines.flow.Flow

class GetCitaByIdUseCase(
    private val repository: CitaRepository
) {
    suspend operator fun invoke(id: Int): Flow<CitaModel?>{
        return repository.getCitaById(id)
    }
}