package com.ligeia.vox

import android.app.Application
import com.ligeia.vox.data.room.AppDatabase
import com.ligeia.vox.data.room.HistoryRepository

class LigeiaApp : Application() {
    lateinit var database: AppDatabase
        private set
    lateinit var historyRepository: HistoryRepository
        private set

    override fun onCreate() {
        super.onCreate()
        database = AppDatabase.getDatabase(applicationContext)
        historyRepository = HistoryRepository(database.historyDao())
    }
}
