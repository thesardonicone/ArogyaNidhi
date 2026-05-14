package com.mindmatrix.arogyaNidhi.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.mindmatrix.arogyaNidhi.data.local.Converters

// ── Family Profile ──────────────────────────────────────────────────────────

data class FamilyProfile(
    val annualIncome: Int = 0,
    val occupation: OccupationType = OccupationType.UNEMPLOYED,
    val isBPL: Boolean = false,
    val state: String = "Karnataka",
    val familySize: Int = 1,
    val hasDisabledMember: Boolean = false,
    val hasSeniorCitizen: Boolean = false,
    val hasPregnantWoman: Boolean = false
)

enum class OccupationType(val displayName: String) {
    FARMER("Farmer / Agricultural Worker"),
    DAILY_WAGE("Daily Wage Worker"),
    SMALL_BUSINESS("Small Business Owner"),
    GOVERNMENT_EMPLOYEE("Government Employee"),
    PRIVATE_EMPLOYEE("Private Employee"),
    UNEMPLOYED("Unemployed"),
    STUDENT("Student")
}

// ── Health Scheme ───────────────────────────────────────────────────────────

@Entity(tableName = "health_schemes")
@TypeConverters(Converters::class)
data class HealthScheme(
    @PrimaryKey val id: String,
    val name: String,
    val fullName: String,
    val description: String,
    val coverageAmount: String,
    val category: SchemeCategory,
    val documents: List<String>,
    val eligibilitySummary: String,
    val maxIncome: Int,       // 0 = no limit
    val requiresBPL: Boolean,
    val targetStates: List<String>, // empty = all India
    val websiteUrl: String,
    val helplineNumber: String,
    val iconEmoji: String
)

enum class SchemeCategory(val displayName: String, val color: Long) {
    HEALTH_INSURANCE("Health Insurance", 0xFF1B8A5A),
    MATERNAL("Maternal & Child", 0xFFE91E8C),
    DISABILITY("Disability Support", 0xFF7B1FA2),
    SENIOR_CITIZEN("Senior Citizen", 0xFF1565C0),
    GENERAL("General Welfare", 0xFFFF7043)
}

// ── Hospital ─────────────────────────────────────────────────────────────────

@Entity(tableName = "hospitals")
data class Hospital(
    @PrimaryKey val id: String,
    val name: String,
    val district: String,
    val state: String,
    val address: String,
    val phone: String,
    val schemesAccepted: String, // comma-separated scheme IDs
    val type: String,             // Government / Private Empaneled
    val emergencyAvailable: Boolean
)

// ── Quiz ─────────────────────────────────────────────────────────────────────

data class QuizQuestion(
    val id: Int,
    val question: String,
    val subtitle: String,
    val type: QuestionType,
    val options: List<String> = emptyList(),
    val hint: String = ""
)

enum class QuestionType {
    SINGLE_CHOICE, BOOLEAN, NUMBER_INPUT, TEXT_INPUT
}

// ── AI Result ────────────────────────────────────────────────────────────────

data class EligibilityResult(
    val eligibleSchemes: List<HealthScheme>,
    val aiInsight: String,
    val priorityScheme: HealthScheme?,
    val totalCoverage: String,
    val nextSteps: List<String>
)
