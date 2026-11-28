# QingXin (清心) — Quit-Relapse Companion

> A privacy-first, fully offline Android app for tracking abstinence streaks,
> understanding triggers, and getting through urges.
> Kotlin · Jetpack Compose · Material 3 · Monet dynamic color

**[中文](README.md)** | English

## 📱 Screenshots

| Home · Streak | Stats · Review | Panic · Breathe |
| :---: | :---: | :---: |
| ![Home](docs/screenshots/home.jpg) | ![Stats](docs/screenshots/stats.jpg) | ![Panic](docs/screenshots/panic.jpg) |

## ✨ Features

- **Streak counter** — a large daily counter with milestone progress (1/3/7/14/21/30/60/90/180/365 days)
- **Relapse journal** — log triggers (boredom / stress / late night / social media…), urge intensity (1–5), and notes
- **Daily mood check-in** — 1–5 score per day with a 14-day trend chart
- **Stats & review** — success rate, best streak, trigger ranking, milestones, full history
- **Panic mode** — guided breathing animation (4s inhale / exhale) + distraction activity list + positive reinforcement
- **Daily reminders** — configurable check-in notification; extra alert during your high-risk hours (e.g. 23:00–1:00)
- **Monet dynamic color** — Material You wallpaper-based theming (Android 12+), optional
- **Manual theme colors** — 6 curated seed palettes when dynamic color is off: Green / Blue / Purple / Rose / Amber / Teal
- **Floating "liquid glass" dock** — glass-style floating navigation bar with 3 adjustable size levels (compact / standard / large)
- **Material 3 Expressive styling** — rounded shapes, large titles, strong type contrast
- **Data export** — one-tap JSON export via the system share sheet

## 🛠 Tech Stack

| Module | Choice |
| --- | --- |
| UI | Jetpack Compose + Material 3 |
| Theming | Monet `dynamicColorScheme` + 6 handcrafted seed palettes |
| Storage | Room (records & moods) + DataStore (settings) |
| Reminders | WorkManager daily notification |
| Export | kotlinx.serialization JSON + share intent |

## 🚀 Build

Requirements: Android Studio Ladybug+ (AGP 8.7.3 / Kotlin 2.0.21), JDK 17, minSdk 26.

```bash
./gradlew :app:assembleDebug
```

The APK lands in `app/build/outputs/apk/debug/app-debug.apk`.

## 📂 Project Structure

```
app/src/main/java/com/qingxin/app/
├── MainActivity.kt          # Entry point, theme wiring
├── QingXinApplication.kt    # DI container + notification channel
├── data/                    # Room, DataStore, JSON export
├── domain/                  # Stats calculation, milestones
├── notify/                  # Daily reminder (WorkManager)
└── ui/
    ├── theme/               # M3 theme, Monet + seed palettes, shapes, type
    ├── home/                # Streak counter, relapse journal, mood check-in
    ├── stats/               # Charts, milestones, history
    ├── panic/               # Breathing animation, distraction activities
    ├── settings/            # Theme colors, dock levels, reminders, export
    └── components/          # Charts & shared cards
```

## 🔒 Privacy

- The manifest declares **no INTERNET permission** — the app cannot send data anywhere
- All data lives on-device (Room / DataStore) and is removed on uninstall
- Only the notification permission is requested (for daily reminders), and it is optional
- No ads, no analytics SDKs, no third-party tracking

The tone of the app is non-judgmental by design: a relapse is data, not failure.

## 📋 Roadmap (v2)

- Home-screen widget (streak at a glance)
- "Urge log" entries that don't reset the counter
- Encrypted backup
- Real backdrop blur for the glass dock (Android 12+)

## License

Released under the [MIT License](LICENSE).
