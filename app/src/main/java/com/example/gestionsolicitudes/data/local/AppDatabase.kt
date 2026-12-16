package com.example.gestionsolicitudes.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.gestionsolicitudes.data.local.dao.HistorialDao
import com.example.gestionsolicitudes.data.local.dao.SolicitudDao
import com.example.gestionsolicitudes.data.local.entity.HistorialEntity
import com.example.gestionsolicitudes.data.local.entity.SolicitudEntity

@Database(
    entities = [
        SolicitudEntity::class,
        HistorialEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun solicitudDao(): SolicitudDao

    abstract fun historialDao(): HistorialDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "gestion_solicitudes_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}