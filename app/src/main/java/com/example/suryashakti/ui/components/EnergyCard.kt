package com.example.suryashakti.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.suryashakti.ui.theme.*

@Composable
fun EnergyCard(title: String, value: String) {
    Card(
        modifier = Modifier
            .padding(8.dp),
        colors = CardDefaults.cardColors(containerColor = DarkNavy)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, color = TextGrey)
            Spacer(modifier = Modifier.height(8.dp))
            Text(value, color = AccentGreen)
        }
    }
}