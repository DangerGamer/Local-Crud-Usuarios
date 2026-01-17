package com.dm.localcrudusuarios.domain.usecase

import com.dm.localcrudusuarios.domain.model.CitaModel
import com.dm.localcrudusuarios.domain.repository.CitaRepository
import kotlinx.coroutines.flow.Flow

class GetCitasUseCase(
    private val repository: CitaRepository
) {
    operator fun invoke(): Flow<List<CitaModel>>{
        return repository.getCitas()
    }
}