package com.example.suryashakti.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.suryashakti.viewmodel.EnergyViewModel

@Composable
fun Report30DaysScreen(
    viewModel: EnergyViewModel,
    onBack: () -> Unit
) {

    val logs by viewModel.logs.collectAsState()

    val totalSavings = logs.sumOf {
        ((it.generation - it.consumption) * 8).toDouble()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(
                onClick = {
                    onBack()
                }
            ) {

                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.Yellow
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = "30-DAY REPORT",
                color = Color.Yellow,
                fontSize = 26.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1A1A1A)
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Estimated Savings",
                    color = Color.White,
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "₹ ${totalSavings.toInt()}",
                    color = Color.Yellow,
                    fontSize = 36.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        logs.take(30).forEach { log ->

            val saving =
                (log.generation - log.consumption) * 8

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1A1A1A)
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "Date: ${log.date}",
                        color = Color.Yellow
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Generated: ${log.generation} kWh",
                        color = Color.White
                    )

                    Text(
                        text = "Consumed: ${log.consumption} kWh",
                        color = Color.White
                    )

                    Text(
                        text = "Weather: ${log.weather}",
                        color = Color.White
                    )

                    Text(
                        text = "Savings: ₹${saving.toInt()}",
                        color = Color.Yellow
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}