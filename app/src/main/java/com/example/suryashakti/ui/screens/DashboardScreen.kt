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
import com.example.suryashakti.ui.components.CircularProgressBar
import com.example.suryashakti.ui.components.EnergyCard
import com.example.suryashakti.utils.EnergyCalculator
import com.example.suryashakti.viewmodel.EnergyViewModel

@Composable
fun DashboardScreen(
    viewModel: EnergyViewModel,
    onNavigateToInput: () -> Unit,
    onNavigateToReport: () -> Unit,
    onNavigateTo30DayReport: () -> Unit
) {

    val logs by viewModel.logs.collectAsState()

    val latestLog =
        if (logs.isNotEmpty()) logs.first()
        else null

    val progress =
        if (latestLog != null && latestLog.consumption != 0f)
            latestLog.generation / latestLog.consumption
        else 0f

    var suggestion = "No data available"

    if (latestLog != null) {

        suggestion =
            when {

                latestLog.generation >= 8f -> {
                    "☀ High solar generation detected. Ideal time for heavy appliances."
                }

                latestLog.generation >= 5f -> {
                    "⚡ Moderate solar production. Good time for regular appliance usage."
                }

                else -> {
                    "🌧 Low solar generation. Try reducing heavy power usage."
                }
            }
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
                onClick = { }
            ) {

                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.Yellow
                )
            }

            Spacer(modifier = Modifier.width(4.dp))

            Text(
                text = "SURYA-SHAKTI",
                color = Color.Yellow,
                fontSize = 28.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1A1A1A)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = suggestion,
                color = Color.White,
                modifier = Modifier.padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {

            CircularProgressBar(
                progress = progress.coerceIn(0f, 1f)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (latestLog != null) {

            val savings =
                EnergyCalculator.calculateSavings(
                    latestLog.generation,
                    latestLog.consumption
                )

            val exportUnits =
                EnergyCalculator.calculateExportEnergy(
                    latestLog.generation,
                    latestLog.consumption
                )

            val exportMoney =
                EnergyCalculator.calculateExportMoney(
                    latestLog.generation,
                    latestLog.consumption
                )

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {

                Box(modifier = Modifier.weight(1f)) {

                    EnergyCard(
                        title = "TODAY GENERATION",
                        value = "${latestLog.generation} kWh"
                    )
                }

                Box(modifier = Modifier.weight(1f)) {

                    EnergyCard(
                        title = "TODAY CONSUMPTION",
                        value = "${latestLog.consumption} kWh"
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {

                Box(modifier = Modifier.weight(1f)) {

                    EnergyCard(
                        title = "EST SAVINGS",
                        value = "₹$savings"
                    )
                }

                Box(modifier = Modifier.weight(1f)) {

                    EnergyCard(
                        title = "WEATHER",
                        value = latestLog.weather
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {

                Box(modifier = Modifier.weight(1f)) {

                    EnergyCard(
                        title = "EXPORTED ENERGY",
                        value = "$exportUnits kWh"
                    )
                }

                Box(modifier = Modifier.weight(1f)) {

                    EnergyCard(
                        title = "EXPORT INCOME",
                        value = "₹$exportMoney"
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                onNavigateToInput()
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Yellow
            ),
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "LOG DATA",
                color = Color.Black
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                onNavigateToReport()
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1A1A1A)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "VIEW WEEKLY PERFORMANCE",
                color = Color.Yellow
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                onNavigateTo30DayReport()
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1A1A1A)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "VIEW 30-DAY REPORT",
                color = Color.Yellow
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}