package com.example.suryashakti.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [EnergyLogEntity::class],
    version = 3
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun energyDao(): EnergyDao
}