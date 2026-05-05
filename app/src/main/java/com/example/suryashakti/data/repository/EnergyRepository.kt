package com.example.suryashakti.data.repository

import com.example.suryashakti.data.local.EnergyDao
import com.example.suryashakti.data.local.EnergyLogEntity

class EnergyRepository(
    private val dao: EnergyDao
) {

    suspend fun insert(
        log: EnergyLogEntity
    ) = dao.insert(log)

    suspend fun delete(
        log: EnergyLogEntity
    ) = dao.delete(log)

    suspend fun getLogs():
            List<EnergyLogEntity> {

        return dao.getAllLogs()
    }
}