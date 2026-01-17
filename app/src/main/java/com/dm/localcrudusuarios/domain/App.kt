package com.dm.localcrudusuarios.domain

import android.app.Application
import com.dm.localcrudusuarios.data.local.database.AppDataBase

class App: Application() {
    val database by lazy {
        AppDataBase.getInstance(this)
    }
}