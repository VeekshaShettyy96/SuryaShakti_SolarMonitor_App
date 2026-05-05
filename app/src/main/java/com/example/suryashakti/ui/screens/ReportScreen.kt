package com.example.suryashakti.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.suryashakti.data.local.EnergyLogEntity
import com.example.suryashakti.viewmodel.EnergyViewModel

@Composable
fun ReportScreen(
    viewModel: EnergyViewModel,
    onBack: () -> Unit
) {

    val logs by viewModel.logs.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            text = "WEEKLY PERFORMANCE",
            color = Color.Yellow,
            fontSize = 26.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1A1A1A)
            )
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                logs.take(7).forEach { log ->

                    Text(
                        text = log.date,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    LinearProgressIndicator(
                        progress = {
                            (log.generation / 10f)
                                .coerceIn(0f, 1f)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(14.dp),
                        color = Color.Yellow,
                        trackColor = Color.DarkGray
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Generated: ${log.generation} kWh",
                        color = Color.Green
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "ACTIVITY LOG",
            color = Color.White,
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        logs.forEach { log ->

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
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Generated: ${log.generation} kWh",
                        color = Color.Green
                    )

                    Text(
                        text = "Consumed: ${log.consumption} kWh",
                        color = Color.Red
                    )

                    Text(
                        text = "Weather: ${log.weather}",
                        color = Color.Yellow
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {
                            viewModel.deleteLog(log)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Red
                        )
                    ) {

                        Text(
                            text = "DELETE",
                            color = Color.White
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                onBack()
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("BACK")
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}