package com.mindmatrix.arogyaNidhi.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mindmatrix.arogyaNidhi.ui.theme.*

@Composable
fun HomeScreen(
    onStartQuiz: () -> Unit,
    onViewSchemes: () -> Unit,
    onFindHospitals: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(BackgroundLight),
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {
        item {
            // Hero Banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.verticalGradient(listOf(GreenPrimary, GreenDark)))
                    .padding(horizontal = 24.dp, vertical = 36.dp)
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("🏥", fontSize = 36.sp)
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text("Arogya Nidhi", color = Color.White,
                                fontSize = 24.sp, fontWeight = FontWeight.Bold)
                            Text("Health Scheme Eligibility Checker",
                                color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                    Text(
                        "Don't pay out of pocket.\nDiscover schemes you're eligible for — for free.",
                        color = Color.White.copy(alpha = 0.95f),
                        fontSize = 15.sp, lineHeight = 22.sp
                    )
                    Spacer(Modifier.height(20.dp))
                    Button(
                        onClick = onStartQuiz,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = null, tint = GreenPrimary)
                        Spacer(Modifier.width(8.dp))
                        Text("Check My Eligibility", color = GreenPrimary,
                            fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                }
            }
        }

        item { Spacer(Modifier.height(20.dp)) }

        item {
            Text("What can I do here?", fontWeight = FontWeight.Bold,
                fontSize = 18.sp, color = TextPrimary,
                modifier = Modifier.padding(horizontal = 20.dp))
            Spacer(Modifier.height(12.dp))
        }

        item {
            Row(Modifier.padding(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                FeatureCard(
                    emoji = "📋",
                    title = "Eligibility Quiz",
                    subtitle = "5 simple questions",
                    color = GreenPrimary,
                    modifier = Modifier.weight(1f),
                    onClick = onStartQuiz
                )
                FeatureCard(
                    emoji = "📑",
                    title = "All Schemes",
                    subtitle = "8+ schemes listed",
                    color = InfoBlue,
                    modifier = Modifier.weight(1f),
                    onClick = onViewSchemes
                )
            }
            Spacer(Modifier.height(12.dp))
            Row(Modifier.padding(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                FeatureCard(
                    emoji = "🏨",
                    title = "Hospitals",
                    subtitle = "Find empaneled hospitals",
                    color = SafronAccent,
                    modifier = Modifier.weight(1f),
                    onClick = onFindHospitals
                )
                FeatureCard(
                    emoji = "📞",
                    title = "Helpline",
                    subtitle = "NHM: 104",
                    color = WarningAmber,
                    modifier = Modifier.weight(1f),
                    onClick = {}
                )
            }
        }

        item { Spacer(Modifier.height(24.dp)) }

        item {
            Text("Key Government Schemes", fontWeight = FontWeight.Bold,
                fontSize = 18.sp, color = TextPrimary,
                modifier = Modifier.padding(horizontal = 20.dp))
            Spacer(Modifier.height(12.dp))
        }

        item { SchemeHighlightCard("🏥", "Ayushman Bharat", "₹5 Lakh/year health insurance for all", GreenPrimary) }
        item { SchemeHighlightCard("🤱", "PMMVY", "₹6,000 maternity benefit for pregnant women", Color(0xFFE91E8C)) }
        item { SchemeHighlightCard("🛡️", "PMSBY", "₹2 Lakh accidental insurance at ₹20/year", InfoBlue) }
        item { SchemeHighlightCard("🌟", "Karnataka SADM", "₹1.5 Lakh coverage for BPL families", WarningAmber) }

        item { Spacer(Modifier.height(24.dp)) }

        item {
            Card(
                modifier = Modifier.padding(horizontal = 20.dp).fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = CardLight),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("💡 Did You Know?", fontWeight = FontWeight.Bold, color = GreenDark)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Over 50 crore Indians are eligible for Ayushman Bharat, but many don't know about it. This app helps you find out in just 2 minutes.",
                        color = TextSecondary, fontSize = 13.sp, lineHeight = 20.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun FeatureCard(
    emoji: String,
    title: String,
    subtitle: String,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceLight),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(emoji, fontSize = 28.sp)
            Spacer(Modifier.height(8.dp))
            Text(title, fontWeight = FontWeight.Bold, color = color, fontSize = 14.sp)
            Text(subtitle, color = TextSecondary, fontSize = 11.sp)
        }
    }
}

@Composable
private fun SchemeHighlightCard(emoji: String, name: String, desc: String, color: Color) {
    Card(
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp).fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceLight),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(color.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) { Text(emoji, fontSize = 22.sp) }
            Spacer(Modifier.width(12.dp))
            Column {
                Text(name, fontWeight = FontWeight.SemiBold, color = TextPrimary, fontSize = 14.sp)
                Text(desc, color = TextSecondary, fontSize = 12.sp)
            }
        }
    }
}
