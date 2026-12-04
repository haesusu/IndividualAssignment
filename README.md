# TaskMate

**Smart Study Priority & Workload Planner**  
Course: ICT602 – Mobile Technology and Development

TaskMate is an offline Android application developed in Kotlin to help university students manage coursework deadlines. By entering task details, remaining days, estimated study hours, and difficulty level, students receive a realistic daily study target, an urgency classification, and actionable study advice.

---

## Core Capabilities
- **Workload & Priority Analyzer (`Main`):** Validates user inputs and calculates daily required study hours (`hrs/day`), classifying tasks into *Critical*, *High*, or *Normal* priority tiers.
- **Instant Report Sharing:** Uses Android's native `Intent.ACTION_SEND` to share formatted study summaries via WhatsApp, Telegram, Notes, or email.
- **Offline Task Log (`Saved`):** Persists analyzed tasks locally using `SharedPreferences` so records stay intact across app restarts, with options to reload past entries or clear history.
- **Developer & Repository Info (`About`):** Displays project background, student details, and direct browser access to the source repository.

---

## App Preview

- **Main Screen:** Input form, validation messages, and priority calculation card.
  <img width="768" height="1280" alt="photo_6093738907565495726_y" src="https://github.com/user-attachments/assets/fe367581-03a1-4be1-92d5-20e8cc357f14" />
  
- **Saved Screen:** Persistent task history list with reload and clear functions.
  <img width="768" height="1280" alt="photo_6093738907565495727_y" src="https://github.com/user-attachments/assets/dd0d1b86-e159-42ed-924a-27bef8d14919" />

- **About Screen:** App overview, student profile, and GitHub link.
  <img width="768" height="1280" alt="photo_6093738907565495728_y" src="https://github.com/user-attachments/assets/1776139c-02ac-4574-82a8-1f15f7b4081f" />

---

## Priority Logic Overview
- **Daily Target Formula:** `Estimated Hours ÷ Days Left` (rounded to 1 decimal place).
- **Urgency Tiers:**
  - **CRITICAL - DO NOW:** `Days ≤ 2`, `Daily Target ≥ 4.0 hrs`, or (`Days ≤ 3` with `Hard` difficulty).
  - **HIGH - SCHEDULE SOON:** `Days ≤ 5`, `Daily Target ≥ 2.0 hrs`, or `Hard` difficulty.
  - **NORMAL - ON TRACK:** All other valid inputs.

---

## Getting Started
1. Clone this repository:
   ```bash
   git clone [https://github.com/haesusu/IndividualAssignment.git](https://github.com/haesusu/IndividualAssignment.git)
   Open the project root directory in Android Studio (containing settings.gradle.kts).

2. Wait for Gradle sync to complete (minSdk = 26, compileSdk = 34, ViewBinding enabled).
3. Select the app run configuration and launch on an Android Emulator or physical Android device (Android 8.0 Oreo or higher).
4. To generate a debug APK manually via terminal on Windows, run .\gradlew.bat assembleDebug and locate the file at app/build/outputs/apk/debug/app-debug.apk.

## Project Files

- MainActivity.kt & activity_main.xml — Input validation, priority calculation engine, local saving, and share action.
- SavedActivity.kt & activity_saved.xml — History retrieval from SharedPreferences, clear confirmation dialog, and task reload intent.
- AboutActivity.kt & activity_about.xml — App summary, student credentials, and external browser intent.
- bottom_nav_menu.xml — Navigation bar linking Main, Saved, and About.

## Storage and privacy
SharedPreferences stores task history locally (`TaskMatePrefs` under the `historyList` key). Records are persisted automatically upon valid analysis and remain retained across application restarts until explicitly cleared by the user. The app does not require a login, GPS, or a cloud database. Shared summaries omit student identifiers by default; users choose whether to share study plans with external apps.

## Testing
See the completed test evidence document in the assignment submission. The Android build is verified across 8 structured test cases covering normal, boundary, and invalid inputs, post-restart `SharedPreferences` persistence, record reloading, and the native Android share chooser.

## Known limitations
- Task details are entered manually; no automatic LMS/calendar import, push notifications, or deadline alarms.
- Software input bounds are capped at `1–365` days and `0.5–500.0` estimated hours to match typical academic semester planning.
- Saved history is stored as a formatted text log rather than a relational database (`Room`/`SQLite`), so individual entries cannot be edited or deleted separately.
- No cloud synchronization or cross-device export/import of local history.

## Developer and repository
- Student: AMIRAH SUFI BINTI AZMI
- Student number: 2025242266
- Group / programme: CS2703B2
- Repository: [https://github.com/haesusu/IndividualAssignment](https://github.com/haesusu/IndividualAssignment)
