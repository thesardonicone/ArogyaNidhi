package com.mindmatrix.arogyaNidhi.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.mindmatrix.arogyaNidhi.data.model.OccupationType
import com.mindmatrix.arogyaNidhi.data.model.QuestionType
import com.mindmatrix.arogyaNidhi.ui.theme.*
import com.mindmatrix.arogyaNidhi.viewmodel.QuizAnswer
import com.mindmatrix.arogyaNidhi.viewmodel.QuizViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    onResult: () -> Unit,
    onBack: () -> Unit,
    viewModel: QuizViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.result) {
        if (uiState.result != null) onResult()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Eligibility Quiz", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { if (uiState.currentStep > 0) viewModel.goBack() else onBack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = GreenPrimary,
                    titleContentColor = Color.White, navigationIconContentColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().background(BackgroundLight).padding(padding)
        ) {
            // Progress stepper
            StepperProgressBar(
                currentStep = uiState.currentStep,
                totalSteps = uiState.totalSteps
            )

            if (uiState.isLoading) {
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
            } else if (uiState.currentStep < uiState.totalSteps) {
                val question = viewModel.questions[uiState.currentStep]
                AnimatedContent(
                    targetState = uiState.currentStep,
                    transitionSpec = {
                        slideInHorizontally(tween(300)) { it } togetherWith
                                slideOutHorizontally(tween(300)) { -it }
                    },
                    label = "question"
                ) { _ ->
                    Column(
                        modifier = Modifier.fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(24.dp)
                    ) {
                        Text("Question ${question.id} of ${uiState.totalSteps}",
                            color = GreenPrimary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(8.dp))
                        Text(question.question, fontSize = 22.sp,
                            fontWeight = FontWeight.Bold, color = TextPrimary, lineHeight = 30.sp)
                        Text(question.subtitle, color = TextSecondary, fontSize = 14.sp)
                        Spacer(Modifier.height(24.dp))

                        when (question.type) {
                            QuestionType.NUMBER_INPUT -> IncomeInputStep { income ->
                                viewModel.answerQuestion(QuizAnswer.Income(income))
                            }
                            QuestionType.SINGLE_CHOICE -> {
                                when (uiState.currentStep) {
                                    1 -> OccupationStep { occ ->
                                        viewModel.answerQuestion(QuizAnswer.Occupation(occ))
                                    }
                                    3 -> FamilyDetailsStep { senior, pregnant, disabled ->
                                        viewModel.answerQuestion(QuizAnswer.FamilyDetails(
                                            size = 1, hasSenior = senior,
                                            hasPregnant = pregnant, hasDisabled = disabled
                                        ))
                                    }
                                    4 -> StateStep(question.options) { state ->
                                        viewModel.answerQuestion(QuizAnswer.StateSelection(state))
                                    }
                                    else -> {}
                                }
                            }
                            QuestionType.BOOLEAN -> BPLStep { isBPL ->
                                viewModel.answerQuestion(QuizAnswer.BPLStatus(isBPL))
                            }
                            else -> {}
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StepperProgressBar(currentStep: Int, totalSteps: Int) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(totalSteps) { index ->
            val completed = index < currentStep
            val active = index == currentStep
            Box(
                modifier = Modifier.size(32.dp).clip(CircleShape)
                    .background(when { completed -> GreenPrimary; active -> GreenLight; else -> Color(0xFFE0E0E0) }),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    if (completed) "✓" else "${index + 1}",
                    color = if (completed || active) Color.White else TextHint,
                    fontSize = 12.sp, fontWeight = FontWeight.Bold
                )
            }
            if (index < totalSteps - 1) {
                Box(
                    modifier = Modifier.weight(1f).height(3.dp).padding(horizontal = 4.dp)
                        .background(if (completed) GreenPrimary else Color(0xFFE0E0E0))
                )
            }
        }
    }
    LinearProgressIndicator(
        progress = { (currentStep.toFloat() / totalSteps) },
        modifier = Modifier.fillMaxWidth().height(4.dp),
        color = GreenPrimary, trackColor = Color(0xFFE0E0E0)
    )
}

@Composable
private fun IncomeInputStep(onAnswer: (Int) -> Unit) {
    var text by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column {
        OutlinedTextField(
            value = text, onValueChange = { text = it; error = "" },
            label = { Text("Annual Family Income (₹)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            prefix = { Text("₹ ") },
            isError = error.isNotEmpty(),
            supportingText = { if (error.isNotEmpty()) Text(error) },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = GreenPrimary)
        )
        Spacer(Modifier.height(8.dp))
        listOf("Below ₹50,000", "₹50,000 – ₹1,00,000", "₹1,00,000 – ₹2,50,000", "Above ₹5,00,000")
            .forEach { hint ->
                Text("• $hint", color = TextHint, fontSize = 12.sp,
                    modifier = Modifier.padding(vertical = 2.dp))
            }
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                val income = text.toIntOrNull()
                if (income == null || income < 0) error = "Please enter a valid amount"
                else onAnswer(income)
            },
            modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
        ) { Text("Next →", fontSize = 16.sp, modifier = Modifier.padding(vertical = 4.dp)) }
    }
}

@Composable
private fun OccupationStep(onAnswer: (OccupationType) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        OccupationType.values().forEach { occ ->
            OutlinedCard(
                modifier = Modifier.fillMaxWidth().clickable { onAnswer(occ) },
                shape = RoundedCornerShape(12.dp),
                border = CardDefaults.outlinedCardBorder()
            ) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        when (occ) {
                            OccupationType.FARMER -> "🌾"
                            OccupationType.DAILY_WAGE -> "⚒️"
                            OccupationType.SMALL_BUSINESS -> "🏪"
                            OccupationType.GOVERNMENT_EMPLOYEE -> "🏛️"
                            OccupationType.PRIVATE_EMPLOYEE -> "💼"
                            OccupationType.UNEMPLOYED -> "🏠"
                            OccupationType.STUDENT -> "🎓"
                        }, fontSize = 22.sp
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(occ.displayName, fontSize = 15.sp, color = TextPrimary)
                }
            }
        }
    }
}

@Composable
private fun BPLStep(onAnswer: (Boolean) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        BPLOption("✅ Yes, we have a BPL card", "Below Poverty Line ration card holder", true, onAnswer)
        BPLOption("❌ No, we don't have one", "Not a BPL card holder", false, onAnswer)

        Spacer(Modifier.height(16.dp))
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(Modifier.padding(14.dp)) {
                Text("💡 What is a BPL Card?", fontWeight = FontWeight.SemiBold, color = WarningAmber)
                Spacer(Modifier.height(6.dp))
                Text("A Below Poverty Line (BPL) card is issued by state governments to families with very low income. It gives access to subsidized food, fuel, and healthcare.", color = TextSecondary, fontSize = 13.sp, lineHeight = 20.sp)
            }
        }
    }
}

@Composable
private fun BPLOption(label: String, subtitle: String, value: Boolean, onAnswer: (Boolean) -> Unit) {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth().clickable { onAnswer(value) },
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(label, fontSize = 15.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
            Text(subtitle, fontSize = 12.sp, color = TextSecondary)
        }
    }
}

private data class FamilyOption(
    val label: String,
    val sub: String,
    val checked: Boolean,
    val setter: (Boolean) -> Unit
)

@Composable
private fun FamilyDetailsStep(onAnswer: (Boolean, Boolean, Boolean) -> Unit) {
    var hasSenior by remember { mutableStateOf(false) }
    var hasPregnant by remember { mutableStateOf(false) }
    var hasDisabled by remember { mutableStateOf(false) }

    Column {
        listOf(
            FamilyOption("👴 Senior Citizen (60+)", "Member aged 60 or above", hasSenior) { hasSenior = it },
            FamilyOption("🤱 Pregnant Woman", "Currently pregnant family member", hasPregnant) { hasPregnant = it },
            FamilyOption("♿ Disabled Member", "Person with 40%+ disability", hasDisabled) { hasDisabled = it }
        ).forEach { (label, sub, checked, setter) ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .border(1.dp, if (checked) GreenPrimary else Color(0xFFE0E0E0), RoundedCornerShape(12.dp))
                    .clickable { setter(!checked) }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(label.take(2), fontSize = 24.sp)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(label.drop(2).trim(), fontWeight = FontWeight.Medium, color = TextPrimary)
                    Text(sub, color = TextSecondary, fontSize = 12.sp)
                }
                Checkbox(
                    checked = checked, onCheckedChange = { setter(it) },
                    colors = CheckboxDefaults.colors(checkedColor = GreenPrimary)
                )
            }
            Spacer(Modifier.height(8.dp))
        }

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = { onAnswer(hasSenior, hasPregnant, hasDisabled) },
            modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
        ) { Text("Next →", fontSize = 16.sp, modifier = Modifier.padding(vertical = 4.dp)) }
    }
}

@Composable
private fun StateStep(states: List<String>, onAnswer: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        states.forEach { state ->
            OutlinedCard(
                modifier = Modifier.fillMaxWidth().clickable { onAnswer(state) },
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(state, modifier = Modifier.padding(16.dp),
                    fontSize = 15.sp, color = TextPrimary)
            }
        }
    }
}
