# TaskMate - Student Study Priority & Workload Helper (ICT602)

A native Android utility application built with Kotlin to help university students prioritize assignments and estimate daily study targets based on deadline urgency, estimated hours, and task difficulty.

## Setup Steps
1. Clone or download this repository (`https://github.com/haesusu/IndividualAssignment`).
2. Open the project folder in **Android Studio**.
3. Allow Gradle to sync all dependencies (`compileSdk = 34`, `minSdk = 26`).
4. Run the application on an Android Emulator or physical Android device (Android 8.0+).

## Screenshots
<img width="1504" height="2508" alt="WhatsApp Image 2026-12-02 at 23 58 14" src="https://github.com/user-attachments/assets/3760e16e-97d7-4044-970a-0b48b65491f3" />
<img width="1504" height="2508" alt="WhatsApp Image 2026-12-02 at 23 58 14 (1)" src="https://github.com/user-attachments/assets/ac8b5164-9a53-4dc3-ab15-5074c76aa510" />
<img width="1504" height="2508" alt="WhatsApp Image 2026-12-02 at 23 58 14 (2)" src="https://github.com/user-attachments/assets/f866a91f-9551-4503-a48c-e766b466b97d" />

## Known Limitations
- Task records are stored locally on the device using `SharedPreferences` and do not sync across multiple devices.
- Does not include push notifications or calendar reminders for upcoming deadlines.
