package com.example.gestionsolicitudes.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.gestionsolicitudes.data.local.entity.HistorialEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface HistorialDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(historial: HistorialEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodos(historiales: List<HistorialEntity>)

    @Query(
        """
        SELECT * FROM historial
        WHERE solicitudId = :solicitudId
        ORDER BY fecha DESC
        """
    )
    suspend fun obtenerPorSolicitud(
        solicitudId: String
    ): List<HistorialEntity>

    @Query(
        """
        SELECT * FROM historial
        WHERE solicitudId = :solicitudId
        ORDER BY fecha DESC
        """
    )
    fun observarPorSolicitud(
        solicitudId: String
    ): Flow<List<HistorialEntity>>

    @Query("SELECT * FROM historial ORDER BY fecha DESC")
    suspend fun obtenerTodos(): List<HistorialEntity>

    @Query("DELETE FROM historial WHERE solicitudId = :solicitudId")
    suspend fun eliminarPorSolicitud(solicitudId: String)

    @Query("DELETE FROM historial")
    suspend fun eliminarTodos()
}