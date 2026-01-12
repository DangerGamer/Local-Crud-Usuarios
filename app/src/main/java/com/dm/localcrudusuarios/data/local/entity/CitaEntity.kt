package com.dm.localcrudusuarios.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cita")
data class CitaEntity (
    @PrimaryKey(autoGenerate = true)
    val ci_id: Int = 0,
    val ci_titulo: String,
    val ci_descrip: String,
    val ci_fecha: String,
    val ci_lugar: String,
    val ci_usuario: Int
)