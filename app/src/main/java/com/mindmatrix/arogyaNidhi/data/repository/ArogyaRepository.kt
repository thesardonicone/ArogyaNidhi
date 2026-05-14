package com.mindmatrix.arogyaNidhi.data.repository

import com.mindmatrix.arogyaNidhi.data.local.HospitalDao
import com.mindmatrix.arogyaNidhi.data.local.SchemeDao
import com.mindmatrix.arogyaNidhi.data.local.SeedData
import com.mindmatrix.arogyaNidhi.data.model.*
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ArogyaRepository @Inject constructor(
    private val schemeDao: SchemeDao,
    private val hospitalDao: HospitalDao,
    private val geminiModel: GenerativeModel
) {

    suspend fun initializeData() {
        if (schemeDao.count() == 0) schemeDao.insertAll(SeedData.schemes)
        if (hospitalDao.count() == 0) hospitalDao.insertAll(SeedData.hospitals)
    }

    fun getAllSchemes(): Flow<List<HealthScheme>> = schemeDao.getAllSchemes()

    fun searchHospitals(query: String): Flow<List<Hospital>> =
        if (query.isBlank()) hospitalDao.getAllHospitals()
        else hospitalDao.searchHospitals(query)

    // ── Decision Tree Eligibility Check ──────────────────────────────────────

    suspend fun checkEligibility(profile: FamilyProfile): EligibilityResult {
        val allSchemes = schemeDao.getAllSchemes().first()
        val eligible = mutableListOf<HealthScheme>()

        for (scheme in allSchemes) {
            if (isEligible(profile, scheme)) eligible.add(scheme)
        }

        val aiInsight = getAIInsight(profile, eligible)
        val priority = eligible.firstOrNull { it.id == "ayushman" }
            ?: eligible.firstOrNull { it.category == SchemeCategory.HEALTH_INSURANCE }
            ?: eligible.firstOrNull()

        return EligibilityResult(
            eligibleSchemes = eligible,
            aiInsight = aiInsight,
            priorityScheme = priority,
            totalCoverage = computeCoverage(eligible),
            nextSteps = buildNextSteps(eligible, priority)
        )
    }

    private fun isEligible(profile: FamilyProfile, scheme: HealthScheme): Boolean {
        // Income check
        if (scheme.maxIncome > 0 && profile.annualIncome > scheme.maxIncome) return false
        // BPL check
        if (scheme.requiresBPL && !profile.isBPL) return false
        // State check
        if (scheme.targetStates.isNotEmpty() && profile.state !in scheme.targetStates) return false
        // Special eligibility for certain schemes
        return when (scheme.id) {
            "pmmvy" -> profile.hasPregnantWoman
            "nhm_jssk" -> profile.hasPregnantWoman
            "rashtriya_vayoshri" -> profile.hasSeniorCitizen && profile.isBPL
            "disability" -> profile.hasDisabledMember
            "esis" -> profile.occupation == OccupationType.PRIVATE_EMPLOYEE ||
                    profile.occupation == OccupationType.GOVERNMENT_EMPLOYEE
            else -> true
        }
    }

    private fun computeCoverage(schemes: List<HealthScheme>): String {
        return when {
            schemes.any { it.id == "ayushman" } -> "Up to ₹5,00,000 per year"
            schemes.any { it.id == "sadm" } -> "Up to ₹1,50,000 per year"
            schemes.isEmpty() -> "No coverage found"
            else -> "${schemes.size} schemes available"
        }
    }

    private fun buildNextSteps(schemes: List<HealthScheme>, priority: HealthScheme?): List<String> {
        val steps = mutableListOf<String>()
        if (priority != null) {
            steps.add("Apply for ${priority.name} first — highest benefit")
            steps.add("Collect all required documents listed below")
            steps.add("Visit nearest Common Service Centre (CSC)")
            steps.add("Call helpline ${priority.helplineNumber} for guidance")
        } else {
            steps.add("Visit your nearest PHC (Primary Health Centre)")
            steps.add("Ask for ASHA worker assistance")
            steps.add("Call NHM helpline: 104")
        }
        return steps
    }

    // ── Gemini AI Insight ─────────────────────────────────────────────────────

    private suspend fun getAIInsight(profile: FamilyProfile, schemes: List<HealthScheme>): String {
        return try {
            val schemeNames = schemes.joinToString(", ") { it.name }
            val prompt = """
                You are a compassionate health scheme advisor helping rural Indian families.
                Family profile:
                - Annual Income: ₹${profile.annualIncome}
                - Occupation: ${profile.occupation.displayName}
                - BPL Status: ${if (profile.isBPL) "Yes" else "No"}
                - State: ${profile.state}
                - Family Size: ${profile.familySize}
                - Has Senior Citizen: ${profile.hasSeniorCitizen}
                - Has Pregnant Woman: ${profile.hasPregnantWoman}
                - Has Disabled Member: ${profile.hasDisabledMember}
                
                Eligible schemes: ${if (schemeNames.isEmpty()) "None found" else schemeNames}
                
                Give a warm, encouraging 2-3 sentence insight in simple English (not technical jargon).
                Tell them which scheme is most important for their specific situation and why.
                Keep it under 80 words.
            """.trimIndent()

            val response = geminiModel.generateContent(content { text(prompt) })
            response.text ?: getFallbackInsight(schemes)
        } catch (e: Exception) {
            getFallbackInsight(schemes)
        }
    }

    private fun getFallbackInsight(schemes: List<HealthScheme>): String {
        return when {
            schemes.any { it.id == "ayushman" } ->
                "Great news! Your family qualifies for Ayushman Bharat, which covers up to ₹5 lakh in hospital expenses. This is the most important scheme for you — apply immediately at your nearest government hospital or Common Service Centre."
            schemes.isEmpty() ->
                "Based on your profile, you may not qualify for the schemes we checked. But don't worry — visit your nearest PHC or ASHA worker. They can suggest local state schemes you may be eligible for."
            else ->
                "You qualify for ${schemes.size} government health scheme(s). Collect the listed documents and visit your nearest government office or Common Service Centre to enroll and start benefiting."
        }
    }
}
