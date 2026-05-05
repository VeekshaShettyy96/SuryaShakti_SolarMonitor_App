package com.example.suryashakti

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room
import com.example.suryashakti.data.local.AppDatabase
import com.example.suryashakti.data.repository.EnergyRepository
import com.example.suryashakti.navigation.NavGraph
import com.example.suryashakti.ui.theme.AppTheme
import com.example.suryashakti.viewmodel.EnergyViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "energy_db"
        )
            .fallbackToDestructiveMigration()
            .build()

        val repo = EnergyRepository(db.energyDao())
        val vm = EnergyViewModel(repo)

        setContent {
            AppTheme {
                NavGraph(vm)
            }
        }
    }
}