package com.mindmatrix.arogyaNidhi.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.mindmatrix.arogyaNidhi.data.model.Hospital
import com.mindmatrix.arogyaNidhi.ui.theme.*
import com.mindmatrix.arogyaNidhi.viewmodel.HospitalViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HospitalScreen(
    onBack: () -> Unit,
    viewModel: HospitalViewModel = hiltViewModel()
) {
    val hospitals by viewModel.hospitals.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Empaneled Hospitals", fontWeight = FontWeight.Bold) },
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
        Column(
            modifier = Modifier.fillMaxSize().background(BackgroundLight).padding(padding)
        ) {
            // Search bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = viewModel::updateSearch,
                placeholder = { Text("Search by hospital name or district...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GreenPrimary,
                    unfocusedContainerColor = SurfaceLight,
                    focusedContainerColor = SurfaceLight
                ),
                singleLine = true
            )

            // Info chip
            Row(Modifier.padding(horizontal = 16.dp).padding(bottom = 12.dp)) {
                AssistChip(
                    onClick = {},
                    label = { Text("${hospitals.size} hospitals found", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null,
                        modifier = Modifier.size(14.dp)) }
                )
            }

            if (hospitals.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🏥", fontSize = 48.sp)
                        Spacer(Modifier.height(12.dp))
                        Text("No hospitals found", color = TextSecondary, fontSize = 16.sp)
                        Text("Try a different district name", color = TextHint, fontSize = 13.sp)
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(hospitals) { hospital ->
                        HospitalCard(hospital)
                    }
                }
            }
        }
    }
}

@Composable
private fun HospitalCard(hospital: Hospital) {
    Card(
        modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceLight),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(44.dp)
                        .background(GreenPrimary.copy(0.1f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) { Text("🏥", fontSize = 22.sp) }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(hospital.name, fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                    Text("${hospital.district}, ${hospital.state}", color = TextSecondary, fontSize = 12.sp)
                }
                if (hospital.emergencyAvailable) {
                    AssistChip(
                        onClick = {},
                        label = { Text("24/7", fontSize = 10.sp) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = Color(0xFFFFEBEE), labelColor = ErrorRed
                        )
                    )
                }
            }
            Spacer(Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, contentDescription = null,
                    tint = TextHint, modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(4.dp))
                Text(hospital.address, color = TextSecondary, fontSize = 12.sp)
            }
            Spacer(Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Call, contentDescription = null,
                    tint = GreenPrimary, modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(4.dp))
                Text(hospital.phone, color = GreenPrimary, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                Spacer(Modifier.width(16.dp))
                Box(
                    modifier = Modifier.background(
                        if (hospital.type == "Government") Color(0xFFE8F5E9) else Color(0xFFE3F2FD),
                        RoundedCornerShape(6.dp)
                    ).padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(hospital.type, fontSize = 11.sp,
                        color = if (hospital.type == "Government") SuccessGreen else InfoBlue,
                        fontWeight = FontWeight.SemiBold)
                }
            }
            Spacer(Modifier.height(8.dp))
            Text("Accepts: ${hospital.schemesAccepted.replace(",", " • ").uppercase()}",
                color = TextHint, fontSize = 11.sp)
        }
    }
}
