package com.mindmatrix.arogyaNidhi.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.mindmatrix.arogyaNidhi.data.model.HealthScheme
import com.mindmatrix.arogyaNidhi.ui.theme.*
import com.mindmatrix.arogyaNidhi.viewmodel.QuizViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    onRetake: () -> Unit,
    onViewHospitals: () -> Unit,
    viewModel: QuizViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    // ✅ Show loading instead of blank screen
    if (uiState.isLoading || uiState.result == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CircularProgressIndicator(color = GreenPrimary)
                Spacer(Modifier.height(16.dp))
                Text("🤖 AI is analysing your profile...",
                    color = TextSecondary, fontSize = 14.sp)
                Text("Checking 8 government schemes",
                    color = TextHint, fontSize = 12.sp)
            }
        }
        return
    }

    val result = uiState.result!!

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Your Results", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = GreenPrimary, titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(BackgroundLight).padding(padding),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            // Hero result card
            item {
                Box(
                    modifier = Modifier.fillMaxWidth()
                        .background(Brush.verticalGradient(
                            if (result.eligibleSchemes.isEmpty())
                                listOf(Color(0xFFE53935), Color(0xFFC62828))
                            else listOf(GreenPrimary, GreenDark)
                        ))
                        .padding(24.dp)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()) {
                        Text(
                            if (result.eligibleSchemes.isEmpty()) "😔" else "🎉",
                            fontSize = 56.sp
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            if (result.eligibleSchemes.isEmpty()) "No schemes found"
                            else "You qualify for ${result.eligibleSchemes.size} scheme(s)!",
                            color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(result.totalCoverage, color = Color.White.copy(0.9f), fontSize = 15.sp)
                    }
                }
            }

            // AI Insight
            item {
                Spacer(Modifier.height(16.dp))
                Card(
                    modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF0FFF4)),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🤖", fontSize = 20.sp)
                            Spacer(Modifier.width(8.dp))
                            Text("AI Advisor", fontWeight = FontWeight.Bold,
                                color = GreenPrimary, fontSize = 15.sp)
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(result.aiInsight, color = TextPrimary,
                            fontSize = 14.sp, lineHeight = 22.sp)
                    }
                }
                Spacer(Modifier.height(16.dp))
            }

            // Eligible schemes
            if (result.eligibleSchemes.isNotEmpty()) {
                item {
                    Text("Schemes You Qualify For", fontWeight = FontWeight.Bold,
                        fontSize = 18.sp, color = TextPrimary,
                        modifier = Modifier.padding(horizontal = 16.dp))
                    Spacer(Modifier.height(8.dp))
                }
                items(result.eligibleSchemes) { scheme ->
                    SchemeResultCard(scheme = scheme)
                }
            }

            // Next steps
            item {
                Spacer(Modifier.height(16.dp))
                Text("📋 Next Steps", fontWeight = FontWeight.Bold,
                    fontSize = 18.sp, color = TextPrimary,
                    modifier = Modifier.padding(horizontal = 16.dp))
                Spacer(Modifier.height(8.dp))
                Card(
                    modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceLight)
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        result.nextSteps.forEachIndexed { index, step ->
                            Row(verticalAlignment = Alignment.Top) {
                                Box(
                                    modifier = Modifier.size(24.dp).background(GreenPrimary, shape = RoundedCornerShape(6.dp)),
                                    contentAlignment = Alignment.Center
                                ) { Text("${index + 1}", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold) }
                                Spacer(Modifier.width(10.dp))
                                Text(step, color = TextPrimary, fontSize = 13.sp,
                                    lineHeight = 20.sp, modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }

            // Action buttons
            item {
                Spacer(Modifier.height(24.dp))
                Column(Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = onViewHospitals, modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                    ) {
                        Icon(Icons.Default.LocationOn, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Find Empaneled Hospitals", fontSize = 15.sp,
                            modifier = Modifier.padding(vertical = 4.dp))
                    }
                    OutlinedButton(
                        onClick = { viewModel.resetQuiz(); onRetake() },
                        modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Retake Quiz", fontSize = 15.sp,
                            modifier = Modifier.padding(vertical = 4.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun SchemeResultCard(scheme: HealthScheme) {
    Card(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp).fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceLight),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(scheme.iconEmoji, fontSize = 28.sp)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(scheme.name, fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 16.sp)
                    Text(scheme.coverageAmount, color = GreenPrimary,
                        fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                }
                AssistChip(
                    onClick = {},
                    label = { Text(scheme.category.displayName, fontSize = 10.sp) },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = Color(scheme.category.color).copy(alpha = 0.12f),
                        labelColor = Color(scheme.category.color)
                    )
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(scheme.description, color = TextSecondary, fontSize = 13.sp, lineHeight = 20.sp)
            Spacer(Modifier.height(10.dp))

            // Documents needed
            Text("📄 Documents Needed:", fontWeight = FontWeight.SemiBold,
                color = TextPrimary, fontSize = 13.sp)
            Spacer(Modifier.height(4.dp))
            scheme.documents.forEach { doc ->
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 2.dp)) {
                    Box(Modifier.size(6.dp).background(GreenPrimary, CircleShape()))
                    Spacer(Modifier.width(8.dp))
                    Text(doc, color = TextSecondary, fontSize = 12.sp)
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Call, contentDescription = null,
                        tint = GreenPrimary, modifier = Modifier.size(14.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(scheme.helplineNumber, color = GreenPrimary, fontSize = 12.sp)
                }
            }
        }
    }
}

// Extension for circle shape shorthand
@Composable
private fun CircleShape() = RoundedCornerShape(50)
