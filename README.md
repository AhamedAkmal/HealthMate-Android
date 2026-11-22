# HealthMate – Personal Health & Wellness Tracker

A native Android app for tracking daily health metrics (steps, calories, water), built with Kotlin and Jetpack Compose as part of my Mobile Application Development coursework at Kingston University (via ESU).

## What It Does

HealthMate is a simple, offline-first health tracker. You open it, add your daily numbers, and see your progress against personal goals. Everything stays on your phone, no accounts, no cloud sync, no internet required.

Main features:

- Add daily health records (steps, calories burned, water intake)
- View all past records sorted by date
- Search for records by a specific date
- Edit and delete existing records
- See today's summary on the Dashboard
- Set daily goals and track progress with visual progress bars
- View 7-day weekly statistics with custom-drawn bar charts

## Why I Built It

I wanted to build something useful that also demonstrated the concepts covered in the module: MVVM, Jetpack Compose, SQLite, and clean architecture. HealthMate fits that, it's a real app with real data persistence, not a demo.

## Technology

| Layer | What I Used |
|---|---|
| Language | Kotlin 2.3.20 |
| UI | Jetpack Compose + Material 3 |
| Architecture | MVVM with a three-layer structure (Presentation, Domain, Data) |
| State management | ViewModel + StateFlow |
| Database | Native Android SQLite via SQLiteOpenHelper |
| Build | Gradle Wrapper 9.1.0, AGP 9.0.1 |
| SDK | minSdk 26, targetSdk 36, compileSdk 36 |
| Editor | Visual Studio Code |

## How It's Structured

The app follows a three-layer architecture:

- **Presentation layer** – Jetpack Compose screens and ViewModels. Screens are stateless and just render UI state; ViewModels hold state and handle user actions.
- **Domain layer** – Pure Kotlin models (`HealthRecord`, `DailyGoal`, `WeeklyStats`) and repository interfaces. No Android dependencies here.
- **Data layer** – Repository implementations that talk to SQLite (`HealthDatabaseHelper`) and SharedPreferences (for goals). Handles all the database queries and maps rows to domain objects.

The pattern is straightforward: the UI calls a ViewModel, the ViewModel calls a repository, the repository talks to SQLite, and data flows back up through StateFlow.

## Database

The app uses a single table in `healthmate.db`:

```sql
CREATE TABLE health_records (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    date TEXT NOT NULL UNIQUE,
    steps INTEGER NOT NULL CHECK(steps >= 0),
    calories INTEGER NOT NULL CHECK(calories >= 0),
    water INTEGER NOT NULL CHECK(water >= 0)
)
```

The UNIQUE constraint on date ensures one record per calendar day. The CHECK constraints prevent negative values at the database level (defence in depth alongside form validation).

Daily goals are stored in SharedPreferences rather than SQLite, they're just three integers, and a full table would be overkill for that.


## Building It
You'll need:
- JDK 17
- Android SDK (API 36)
- A physical Android device on API 26+ with USB debugging enabled

**Build a debug APK:**
```
./gradlew assembleDebug
```

**Build the signed release APK:**
```
./gradlew assembleRelease
```

**Install on a connected device:**
```
adb install -r app/build/outputs/apk/release/app-release.apk
```

## Known Limitations
This is a v1.0.0 academic submission, so there are a few things it doesn't do:

- Single user only, no authentication
- Offline, no cloud sync or backup
- One record per date (can't log morning and evening separately)
- No data export or import
- No reminder notifications
- R8/ProGuard minification is off - I preferred stability over APK size for this submission

## About
**Ahamed Akmal** (BSc (Hons) Software Engineering (Top-up))