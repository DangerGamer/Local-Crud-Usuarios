package com.dm.localcrudusuarios.data.local.entity.mappers

import com.dm.localcrudusuarios.data.local.entity.CitaEntity
import com.dm.localcrudusuarios.domain.model.CitaModel

fun CitaEntity.toDomain() = CitaModel(
    ci_id = ci_id,
    ci_titulo = ci_titulo,
    ci_descrip = ci_descrip,
    ci_fecha = ci_fecha,
    ci_lugar = ci_lugar,
    ci_usuario = ci_usuario
)

fun CitaModel.toEntity() = CitaEntity(
    ci_id = ci_id,
    ci_titulo = ci_titulo,
    ci_descrip = ci_descrip,
    ci_fecha = ci_fecha,
    ci_lugar = ci_lugar,
    ci_usuario = ci_usuario
)