# Arogya Nidhi — Android App
IT'S LIVE GO CHECK IT OUT CLICK ON THE LINK:- https://arogya-nidhi-web--vishwajeetdhali.replit.app/
## MindMatrix VTU Internship Program | Project 61
### Android App Development using GenAI — Healthcare

---

## 🚀 Quick Setup (5 Steps)

### 1. Open in Android Studio
- Open Android Studio (Hedgehog or newer)
- `File → Open` → select the `ArogyaNidhi` folder
- Wait for Gradle sync to complete (~2-3 minutes first time)

### 2. Add Your Gemini API Key
- Go to [Google AI Studio](https://aistudio.google.com/apikey) → get your free API key
- Open `app/build.gradle`
- Replace `YOUR_GEMINI_API_KEY_HERE` with your actual key:
  ```
  buildConfigField("String", "GEMINI_API_KEY", "\"AIza...your_key_here\"")
  ```

### 3. Connect a Device or Start Emulator
- Physical device: Enable USB Debugging in Developer Options
- Emulator: AVD Manager → Create → Pixel 7 API 34

### 4. Run the App
- Click ▶ Run (Shift+F10)
- The app will install and launch automatically

### 5. Build APK
- `Build → Build Bundle(s) / APK(s) → Build APK(s)`
- APK will be at: `app/build/outputs/apk/debug/app-debug.apk`

---

## 📱 App Features

| Feature | Description |
|---------|-------------|
| 🏥 Splash Screen | Animated branded intro |
| 🏠 Home Screen | Overview + quick actions |
| 📋 Eligibility Quiz | 5-question stepper UI |
| 🤖 AI Insight | Gemini-powered personalized advice |
| 📑 Decision Tree | Kotlin offline eligibility logic |
| 📄 Document Guide | Per-scheme document checklist |
| 🏨 Hospital Finder | Searchable by district (Room DB) |
| 📊 All Schemes | 8+ government schemes listed |

## 🏗 Architecture

```
MVVM + Hilt + Room + Jetpack Compose
├── data/
│   ├── model/         → Data classes (HealthScheme, Hospital, FamilyProfile)
│   ├── local/         → Room DB, DAOs, SeedData
│   └── repository/    → ArogyaRepository (Decision Tree + Gemini)
├── di/                → Hilt modules
├── ui/
│   ├── screens/       → Composable screens
│   └── theme/         → Colors, typography
└── viewmodel/         → QuizViewModel, HospitalViewModel
```

## 🎯 Schemes Covered
1. Ayushman Bharat PM-JAY (₹5 lakh)
2. ESIC Scheme (organized sector)
3. PMMVY Maternity Benefit
4. JSSK Free Delivery Scheme
5. Karnataka SADM (₹1.5 lakh)
6. ADIP Disability Scheme
7. Rashtriya Vayoshri Yojana (seniors)
8. PMSBY Accident Insurance

## 🛠 Tech Stack
- **Language:** Kotlin
- **UI:** Jetpack Compose + Material3
- **DI:** Hilt
- **DB:** Room (local hospitals + schemes)
- **AI:** Google Gemini 1.5 Flash
- **Architecture:** MVVM
- **Min SDK:** 26 (Android 8.0)
