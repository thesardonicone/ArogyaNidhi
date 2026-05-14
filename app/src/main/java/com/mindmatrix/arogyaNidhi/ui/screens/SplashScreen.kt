package com.mindmatrix.arogyaNidhi.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mindmatrix.arogyaNidhi.ui.theme.GreenDark
import com.mindmatrix.arogyaNidhi.ui.theme.GreenPrimary
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    var alpha by remember { mutableFloatStateOf(0f) }
    var scale by remember { mutableFloatStateOf(0.8f) }

    val animAlpha by animateFloatAsState(
        targetValue = alpha, animationSpec = tween(800), label = "alpha"
    )
    val animScale by animateFloatAsState(
        targetValue = scale, animationSpec = spring(dampingRatio = 0.6f), label = "scale"
    )

    LaunchedEffect(Unit) {
        alpha = 1f; scale = 1f
        delay(2200)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(GreenPrimary, GreenDark))),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.alpha(animAlpha).scale(animScale)
        ) {
            Text("🏥", fontSize = 72.sp)
            Spacer(Modifier.height(16.dp))
            Text(
                "Arogya Nidhi",
                color = androidx.compose.ui.graphics.Color.White,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "आपका स्वास्थ्य, आपका अधिकार",
                color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.8f),
                fontSize = 14.sp
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "Your Health Scheme Guide",
                color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.7f),
                fontSize = 13.sp
            )
        }

        Text(
            "MindMatrix VTU Internship Program",
            color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.5f),
            fontSize = 11.sp,
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 32.dp)
        )
    }
}
