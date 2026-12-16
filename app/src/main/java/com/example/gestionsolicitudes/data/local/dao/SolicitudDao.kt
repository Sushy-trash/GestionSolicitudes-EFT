package com.example.gestionsolicitudes.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.gestionsolicitudes.data.local.entity.SolicitudEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SolicitudDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(solicitud: SolicitudEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodas(solicitudes: List<SolicitudEntity>)

    @Update
    suspend fun actualizar(solicitud: SolicitudEntity)

    @Query("SELECT * FROM solicitudes ORDER BY fechaCreacion DESC")
    suspend fun obtenerTodas(): List<SolicitudEntity>

    @Query("SELECT * FROM solicitudes ORDER BY fechaCreacion DESC")
    fun observarSolicitudes(): Flow<List<SolicitudEntity>>

    @Query("SELECT * FROM solicitudes WHERE id = :id LIMIT 1")
    suspend fun obtenerPorId(id: String): SolicitudEntity?

    @Query("SELECT * FROM solicitudes WHERE codigo = :codigo LIMIT 1")
    suspend fun obtenerPorCodigo(codigo: String): SolicitudEntity?

    @Query("DELETE FROM solicitudes WHERE id = :id")
    suspend fun eliminarPorId(id: String)

    @Query("DELETE FROM solicitudes")
    suspend fun eliminarTodas()
}