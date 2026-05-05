package com.example.suryashakti.ui.components
import androidx.compose.ui.Alignment
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.suryashakti.ui.theme.*

@Composable
fun CircularProgressBar(progress: Float) {

    Box(contentAlignment = Alignment.Center, modifier = Modifier.size(150.dp)) {

        Canvas(modifier = Modifier.fillMaxSize()) {

            drawArc(
                color = LightNavy,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(20f, cap = StrokeCap.Round)
            )

            drawArc(
                color = AccentGreen,
                startAngle = -90f,
                sweepAngle = 360 * progress,
                useCenter = false,
                style = Stroke(20f, cap = StrokeCap.Round)
            )
        }

        Text("${(progress * 100).toInt()}%", color = TextWhite)
    }
}