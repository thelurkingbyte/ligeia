package com.ligeia.vox.data.room

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [ListeningHistory::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun historyDao(): HistoryDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: android.content.Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "ligeia_database"
                )
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
