package com.example.suryashakti.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CircularProgressBar(
    progress: Float
) {

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(180.dp)
    ) {

        Canvas(
            modifier = Modifier.fillMaxSize()
        ) {

            drawArc(
                color = Color.DarkGray,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(
                    width = 22f,
                    cap = StrokeCap.Round
                )
            )

            drawArc(
                color = Color.Yellow,
                startAngle = -90f,
                sweepAngle = 360 * progress,
                useCenter = false,
                style = Stroke(
                    width = 22f,
                    cap = StrokeCap.Round
                )
            )
        }

        Text(
            text = "${(progress * 100).toInt()}%",
            color = Color.Yellow,
            fontSize = 28.sp
        )
    }
}