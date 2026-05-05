package com.example.suryashakti.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "energy_logs")
data class EnergyLogEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val date: String,

    val generation: Float,

    val consumption: Float,

    val weather: String,

    val timestamp: Long = System.currentTimeMillis()
)