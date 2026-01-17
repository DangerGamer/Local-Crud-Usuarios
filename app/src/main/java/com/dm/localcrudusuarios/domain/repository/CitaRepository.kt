package com.dm.localcrudusuarios.domain.repository

import com.dm.localcrudusuarios.domain.model.CitaModel
import kotlinx.coroutines.flow.Flow

interface CitaRepository {
    fun getCitas(): Flow<List<CitaModel>>

    fun getCitaById(id: Int): Flow<CitaModel?>

    suspend fun insertCita(citaModel: CitaModel)

    suspend fun deleteCita(id: Int)

    suspend fun updateCita(citaModel: CitaModel)
}