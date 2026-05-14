package com.mindmatrix.arogyaNidhi.data.local

import com.mindmatrix.arogyaNidhi.data.model.HealthScheme
import com.mindmatrix.arogyaNidhi.data.model.Hospital
import com.mindmatrix.arogyaNidhi.data.model.SchemeCategory

object SeedData {

    val schemes = listOf(
        HealthScheme(
            id = "ayushman",
            name = "Ayushman Bharat",
            fullName = "Ayushman Bharat Pradhan Mantri Jan Arogya Yojana (PM-JAY)",
            description = "World's largest health insurance scheme providing ₹5 lakh coverage per family per year for secondary and tertiary hospitalization.",
            coverageAmount = "₹5,00,000 per family/year",
            category = SchemeCategory.HEALTH_INSURANCE,
            documents = listOf(
                "Aadhaar Card",
                "BPL / Ration Card",
                "Income Certificate (< ₹5 lakh)",
                "Family Photo",
                "Mobile Number linked to Aadhaar"
            ),
            eligibilitySummary = "BPL families or socio-economically deprived households",
            maxIncome = 500000,
            requiresBPL = false,
            targetStates = emptyList(),
            websiteUrl = "https://pmjay.gov.in",
            helplineNumber = "14555",
            iconEmoji = "🏥"
        ),
        HealthScheme(
            id = "esis",
            name = "ESIC Scheme",
            fullName = "Employees' State Insurance Scheme",
            description = "Comprehensive social security for workers in organized sector. Covers medical, sickness, maternity, and disability benefits.",
            coverageAmount = "Full medical + cash benefits",
            category = SchemeCategory.HEALTH_INSURANCE,
            documents = listOf(
                "Employee ID",
                "Aadhaar Card",
                "ESI Card",
                "Employer Certificate"
            ),
            eligibilitySummary = "Employees earning up to ₹21,000/month in notified establishments",
            maxIncome = 252000,
            requiresBPL = false,
            targetStates = emptyList(),
            websiteUrl = "https://esic.gov.in",
            helplineNumber = "1800-11-2526",
            iconEmoji = "👷"
        ),
        HealthScheme(
            id = "pmmvy",
            name = "PMMVY",
            fullName = "Pradhan Mantri Matru Vandana Yojana",
            description = "Maternity benefit of ₹6,000 for pregnant women and lactating mothers for the first living child.",
            coverageAmount = "₹6,000 cash benefit",
            category = SchemeCategory.MATERNAL,
            documents = listOf(
                "Aadhaar Card",
                "Bank Account Passbook",
                "MCP Card (Mother Child Protection Card)",
                "Pregnancy Registration Certificate"
            ),
            eligibilitySummary = "Pregnant women (19+ years) for first living child",
            maxIncome = 0,
            requiresBPL = false,
            targetStates = emptyList(),
            websiteUrl = "https://pmmvy.wcd.gov.in",
            helplineNumber = "7998799804",
            iconEmoji = "🤱"
        ),
        HealthScheme(
            id = "nhm_jssk",
            name = "JSSK",
            fullName = "Janani Shishu Suraksha Karyakram",
            description = "Free and cashless services to pregnant women including normal deliveries, C-sections, medicines, diagnostics, diet, and transport.",
            coverageAmount = "Free delivery + transport + medicines",
            category = SchemeCategory.MATERNAL,
            documents = listOf(
                "Aadhaar Card",
                "Pregnancy Certificate",
                "BPL Card (preferred but not mandatory)"
            ),
            eligibilitySummary = "All pregnant women delivering at government health facilities",
            maxIncome = 0,
            requiresBPL = false,
            targetStates = emptyList(),
            websiteUrl = "https://nhm.gov.in",
            helplineNumber = "104",
            iconEmoji = "👶"
        ),
        HealthScheme(
            id = "sadm",
            name = "SADM (Karnataka)",
            fullName = "Suvarna Arogya Suraksha Trust – Karnataka",
            description = "Karnataka state scheme providing health coverage for BPL families not covered under Ayushman Bharat.",
            coverageAmount = "₹1,50,000 per family/year",
            category = SchemeCategory.HEALTH_INSURANCE,
            documents = listOf(
                "Ration Card (BPL)",
                "Aadhaar Card",
                "Caste Certificate (if applicable)",
                "Income Certificate"
            ),
            eligibilitySummary = "BPL families in Karnataka not covered by PM-JAY",
            maxIncome = 150000,
            requiresBPL = true,
            targetStates = listOf("Karnataka"),
            websiteUrl = "https://arogya.karnataka.gov.in",
            helplineNumber = "104",
            iconEmoji = "🌟"
        ),
        HealthScheme(
            id = "disability",
            name = "ADIP Scheme",
            fullName = "Assistance to Disabled Persons Scheme",
            description = "Provides aids and assistive devices to persons with disabilities from low income groups.",
            coverageAmount = "Assistive devices up to ₹10,000",
            category = SchemeCategory.DISABILITY,
            documents = listOf(
                "Disability Certificate (40%+ disability)",
                "Aadhaar Card",
                "Income Certificate (< ₹2.5 lakh)",
                "Age Proof"
            ),
            eligibilitySummary = "Persons with 40%+ disability and income below ₹2.5 lakh",
            maxIncome = 250000,
            requiresBPL = false,
            targetStates = emptyList(),
            websiteUrl = "https://disabilityaffairs.gov.in",
            helplineNumber = "1800-11-4515",
            iconEmoji = "♿"
        ),
        HealthScheme(
            id = "rashtriya_vayoshri",
            name = "Rashtriya Vayoshri Yojana",
            fullName = "Rashtriya Vayoshri Yojana – Senior Citizen Aid",
            description = "Free assistive living devices (spectacles, hearing aids, dentures, walking sticks) for senior citizens below poverty line.",
            coverageAmount = "Free assistive devices",
            category = SchemeCategory.SENIOR_CITIZEN,
            documents = listOf(
                "Age Proof (60+ years)",
                "BPL Certificate / Ration Card",
                "Aadhaar Card",
                "Medical Certificate for device need"
            ),
            eligibilitySummary = "Senior citizens (60+) from BPL households",
            maxIncome = 0,
            requiresBPL = true,
            targetStates = emptyList(),
            websiteUrl = "https://alimco.in",
            helplineNumber = "1800-180-5129",
            iconEmoji = "👴"
        ),
        HealthScheme(
            id = "pmsby",
            name = "PMSBY",
            fullName = "Pradhan Mantri Suraksha Bima Yojana",
            description = "Accidental death and disability insurance cover for ₹2 lakh at just ₹20/year premium.",
            coverageAmount = "₹2,00,000 accidental insurance",
            category = SchemeCategory.GENERAL,
            documents = listOf(
                "Aadhaar Card",
                "Bank Account",
                "Mobile Number"
            ),
            eligibilitySummary = "Any Indian citizen aged 18-70 with a bank account",
            maxIncome = 0,
            requiresBPL = false,
            targetStates = emptyList(),
            websiteUrl = "https://jansuraksha.gov.in",
            helplineNumber = "1800-180-1111",
            iconEmoji = "🛡️"
        )
    )

    val hospitals = listOf(
        Hospital("h1", "Victoria Hospital", "Bengaluru", "Karnataka",
            "Fort Road, Bengaluru 560002", "080-22867551",
            "ayushman,sadm,esis", "Government", true),
        Hospital("h2", "Bowring & Lady Curzon Hospital", "Bengaluru", "Karnataka",
            "Shivajinagar, Bengaluru 560001", "080-25586914",
            "ayushman,sadm", "Government", true),
        Hospital("h3", "K C General Hospital", "Bengaluru", "Karnataka",
            "Malleswaram, Bengaluru 560003", "080-23460234",
            "ayushman,sadm", "Government", true),
        Hospital("h4", "Manipal Hospital (Empaneled)", "Bengaluru", "Karnataka",
            "Old Airport Road, Bengaluru 560017", "080-25023344",
            "ayushman,esis", "Private Empaneled", true),
        Hospital("h5", "Narayana Health (HAL)", "Bengaluru", "Karnataka",
            "HAL Airport Road, Bengaluru 560017", "1800-309-2333",
            "ayushman,pmsby", "Private Empaneled", true),
        Hospital("h6", "District Hospital Mysuru", "Mysuru", "Karnataka",
            "K R Hospital Road, Mysuru 570001", "0821-2423181",
            "ayushman,sadm,pmmvy", "Government", true),
        Hospital("h7", "NIMHANS", "Bengaluru", "Karnataka",
            "Hosur Road, Bengaluru 560029", "080-46110007",
            "ayushman,esis", "Government", false),
        Hospital("h8", "Kidwai Memorial Cancer Institute", "Bengaluru", "Karnataka",
            "Dr. M H Marigowda Road, Bengaluru 560029", "080-26995000",
            "ayushman,sadm", "Government", false),
        Hospital("h9", "District Hospital Hubli", "Dharwad", "Karnataka",
            "Vidyanagar, Hubli 580021", "0836-2213344",
            "ayushman,sadm", "Government", true),
        Hospital("h10", "ESI Hospital Rajajinagar", "Bengaluru", "Karnataka",
            "Rajajinagar, Bengaluru 560010", "080-23502222",
            "esis", "Government", true),
    )
}
