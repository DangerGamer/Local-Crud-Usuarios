package com.dm.localcrudusuarios.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.dm.localcrudusuarios.data.local.dao.CitaDao
import com.dm.localcrudusuarios.data.local.dao.UsuarioDao
import com.dm.localcrudusuarios.data.local.entity.CitaEntity
import com.dm.localcrudusuarios.data.local.entity.UsuarioEntity

@Database(
    entities = [UsuarioEntity::class, CitaEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDataBase : RoomDatabase() {
    abstract fun usuarioDao() : UsuarioDao
    abstract fun citaDao() : CitaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDataBase? = null

        fun getInstance(context: Context): AppDataBase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDataBase::class.java,
                    "bd_citas"
                ).build().also { INSTANCE = it }
            }
        }
    }

}