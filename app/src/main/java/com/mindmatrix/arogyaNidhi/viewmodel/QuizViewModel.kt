package com.mindmatrix.arogyaNidhi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindmatrix.arogyaNidhi.data.model.*
import com.mindmatrix.arogyaNidhi.data.repository.ArogyaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class QuizUiState(
    val currentStep: Int = 0,
    val totalSteps: Int = 5,
    val profile: FamilyProfile = FamilyProfile(),
    val isLoading: Boolean = false,
    val result: EligibilityResult? = null,
    val error: String? = null
)

sealed class QuizAnswer {
    data class Income(val amount: Int) : QuizAnswer()
    data class Occupation(val type: OccupationType) : QuizAnswer()
    data class BPLStatus(val isBPL: Boolean) : QuizAnswer()
    data class FamilyDetails(
        val size: Int,
        val hasSenior: Boolean,
        val hasPregnant: Boolean,
        val hasDisabled: Boolean
    ) : QuizAnswer()
    data class StateSelection(val state: String) : QuizAnswer()
}

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val repository: ArogyaRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    val questions = listOf(
        QuizQuestion(1, "What is your family's yearly income?", "Include all sources of income", QuestionType.NUMBER_INPUT, hint = "Enter in Rupees (e.g. 120000)"),
        QuizQuestion(2, "What is your main occupation?", "Select the best match", QuestionType.SINGLE_CHOICE,
            options = OccupationType.values().map { it.displayName }),
        QuizQuestion(3, "Does your family have a BPL card?", "Below Poverty Line ration card", QuestionType.BOOLEAN),
        QuizQuestion(4, "Tell us about your family", "Select all that apply", QuestionType.SINGLE_CHOICE,
            options = listOf("Has a Senior Citizen (60+)", "Has a Pregnant Woman", "Has a Disabled Member", "None of the above")),
        QuizQuestion(5, "Which state are you from?", "For state-specific schemes", QuestionType.SINGLE_CHOICE,
            options = listOf("Karnataka", "Maharashtra", "Tamil Nadu", "Andhra Pradesh", "Telangana", "Kerala", "Other"))
    )

    fun answerQuestion(answer: QuizAnswer) {
        val current = _uiState.value
        val updatedProfile = when (answer) {
            is QuizAnswer.Income -> current.profile.copy(annualIncome = answer.amount)
            is QuizAnswer.Occupation -> current.profile.copy(occupation = answer.type)
            is QuizAnswer.BPLStatus -> current.profile.copy(isBPL = answer.isBPL)
            is QuizAnswer.FamilyDetails -> current.profile.copy(
                familySize = answer.size,
                hasSeniorCitizen = answer.hasSenior,
                hasPregnantWoman = answer.hasPregnant,
                hasDisabledMember = answer.hasDisabled
            )
            is QuizAnswer.StateSelection -> current.profile.copy(state = answer.state)
        }

        val nextStep = current.currentStep + 1
        _uiState.update { it.copy(profile = updatedProfile, currentStep = nextStep) }

        if (nextStep >= current.totalSteps) {
            checkEligibility(updatedProfile)
        }
    }

    private fun checkEligibility(profile: FamilyProfile) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                val result = repository.checkEligibility(profile)
                _uiState.update { it.copy(result = result, isLoading = false) }
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message, isLoading = false) }
            }
        }
    }

    fun resetQuiz() {
        _uiState.update { QuizUiState() }
    }

    fun goBack() {
        val current = _uiState.value
        if (current.currentStep > 0) {
            _uiState.update { it.copy(currentStep = it.currentStep - 1) }
        }
    }
}
