package com.example.suryashakti.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface EnergyDao {

    @Insert
    suspend fun insert(log: EnergyLogEntity)

    @Delete
    suspend fun delete(log: EnergyLogEntity)

    @Query("SELECT * FROM energy_logs ORDER BY timestamp DESC")
    suspend fun getAllLogs(): List<EnergyLogEntity>
}