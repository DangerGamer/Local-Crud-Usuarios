package com.dm.localcrudusuarios.data.repository

import com.dm.localcrudusuarios.data.local.dao.CitaDao
import com.dm.localcrudusuarios.data.local.entity.mappers.toDomain
import com.dm.localcrudusuarios.data.local.entity.mappers.toEntity
import com.dm.localcrudusuarios.domain.model.CitaModel
import com.dm.localcrudusuarios.domain.repository.CitaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CitaRepositoryImplementation(
    private val citaDao: CitaDao
) : CitaRepository {

    override fun getCitas(): Flow<List<CitaModel>> = citaDao.getCitas().map {
        list -> list.map { it.toDomain() }
    }

    override fun getCitaById(id: Int): CitaModel {
        return citaDao.getCitaById(id).toDomain()
    }

    override suspend fun insertCita(citaModel: CitaModel) {
        citaDao.inertCita(citaModel.toEntity())
    }

    override suspend fun deleteCita(id: Int) {
        citaDao.deleteCita(id)
    }

    override suspend fun updateCita(citaModel: CitaModel) {
        citaDao.updateCita(citaModel.toEntity())
    }

}