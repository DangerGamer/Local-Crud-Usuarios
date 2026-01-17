package com.dm.localcrudusuarios.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.dm.localcrudusuarios.data.local.entity.CitaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CitaDao {
    @Query("SELECT * FROM cita")
    fun getCitas(): Flow<List<CitaEntity>>

    @Query("SELECT * FROM cita WHERE ci_id = :ci_id")
    fun getCitaById(ci_id: Int): Flow<CitaEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inertCita(citaEntity: CitaEntity)

    @Query("DELETE FROM cita WHERE ci_id = :ci_id")
    suspend fun deleteCita(ci_id: Int)

    @Update
    suspend fun updateCita(citaEntity: CitaEntity)
}