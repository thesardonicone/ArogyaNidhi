package com.mindmatrix.arogyaNidhi.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.mindmatrix.arogyaNidhi.data.local.SeedData
import com.mindmatrix.arogyaNidhi.data.model.HealthScheme
import com.mindmatrix.arogyaNidhi.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllSchemesScreen(onBack: () -> Unit) {
    val schemes = SeedData.schemes

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("All Health Schemes", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = GreenPrimary, titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(BackgroundLight).padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Text("${schemes.size} Government Health Schemes",
                    color = TextSecondary, fontSize = 13.sp, modifier = Modifier.padding(bottom = 4.dp))
            }
            items(schemes) { scheme ->
                AllSchemeCard(scheme)
            }
        }
    }
}

@Composable
private fun AllSchemeCard(scheme: HealthScheme) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceLight),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row {
                Text(scheme.iconEmoji, fontSize = 30.sp)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(scheme.name, fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 16.sp)
                    Text(scheme.fullName, color = TextHint, fontSize = 11.sp, lineHeight = 16.sp)
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(scheme.description, color = TextSecondary, fontSize = 13.sp, lineHeight = 20.sp)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(
                    onClick = {},
                    label = { Text(scheme.coverageAmount, fontSize = 11.sp) },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = GreenPrimary.copy(0.1f), labelColor = GreenDark
                    )
                )
                if (scheme.requiresBPL) {
                    AssistChip(
                        onClick = {},
                        label = { Text("BPL Required", fontSize = 11.sp) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = Color(0xFFFFF8E1), labelColor = WarningAmber
                        )
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Text("Helpline: ${scheme.helplineNumber}", color = GreenPrimary,
                fontSize = 12.sp, fontWeight = FontWeight.Medium)
        }
    }
}
