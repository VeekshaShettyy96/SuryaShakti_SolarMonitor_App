package com.example.suryashakti.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.suryashakti.data.local.EnergyLogEntity
import com.example.suryashakti.data.repository.EnergyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class EnergyViewModel(
    private val repo: EnergyRepository
) : ViewModel() {

    private val _logs =
        MutableStateFlow<List<EnergyLogEntity>>(emptyList())

    val logs: StateFlow<List<EnergyLogEntity>> = _logs

    init {
        loadLogs()
    }

    private fun loadLogs() {

        viewModelScope.launch {

            _logs.value = repo.getLogs()
        }
    }

    fun addLog(
        date: String,
        gen: Float,
        cons: Float,
        weather: String
    ) {

        viewModelScope.launch {

            repo.insert(
                EnergyLogEntity(
                    date = date,
                    generation = gen,
                    consumption = cons,
                    weather = weather
                )
            )

            loadLogs()
        }
    }

    fun deleteLog(
        log: EnergyLogEntity
    ) {

        viewModelScope.launch {

            repo.delete(log)

            loadLogs()
        }
    }
}