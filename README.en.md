# QingXin (清心) — Quit-Relapse Companion App

**English** | [中文](README.md)

A privacy-first Android app for tracking abstinence streaks, understanding triggers,
and getting through urges — with **no internet permission at all**.

Built with Kotlin, Jetpack Compose, and Material 3 (Material You dynamic color).

## Features

- **Streak counter** — a large daily counter with milestone progress (1/3/7/14/21/30/60/90/180/365 days)
- **Relapse journal** — log triggers (boredom / stress / late night / social media…), urge intensity (1–5), and notes
- **Daily mood check-in** — 1–5 score per day with a 14-day trend chart
- **Stats & review** — success rate, best streak, trigger ranking, milestones, full history
- **Panic mode** — guided breathing animation + distraction activity list + positive reinforcement
- **Daily reminders** — configurable check-in notification; extra alert during your high-risk hours
- **Monet dynamic color** — Material You wallpaper-based theming (Android 12+), optional
- **Manual theme colors** — 6 curated seed palettes (Green / Blue / Purple / Rose / Amber / Teal) when dynamic color is off
- **Floating "liquid glass" dock** — translucent glass-style bottom dock with 3 adjustable size levels
- **Data export** — one-tap JSON export via the system share sheet
- **Material 3 Expressive styling** — rounded shapes, large titles, strong type contrast

## Tech Stack

| Module | Choice |
| --- | --- |
| UI | Jetpack Compose + Material 3 |
| Theming | Monet `dynamicColorScheme` + handcrafted seed palettes |
| Storage | Room (records & moods) + DataStore (settings) |
| Reminders | WorkManager daily notification |
| Export | kotlinx.serialization JSON + share intent |

## Requirements

- Android Studio Ladybug or newer (AGP 8.7.3 / Kotlin 2.0.21)
- JDK 17
- minSdk 26 (Android 8.0+), targetSdk 35

## Build

Open the project root in Android Studio and let Gradle sync, or build from the CLI:

```
./gradlew :app:assembleDebug
```

The APK lands in `app/build/outputs/apk/debug/app-debug.apk`.

## Project Structure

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
    ├── settings/            # Theme, reminders, export
    └── components/          # Charts & shared cards
```

## Privacy

- The manifest declares **no INTERNET permission** — the app cannot send data anywhere
- All data lives on-device (Room / DataStore) and is removed on uninstall
- See [docs/PRIVACY_POLICY.en.md](docs/PRIVACY_POLICY.en.md) for the full privacy policy template

The tone of the app is non-judgmental by design: a relapse is data, not failure.

## Roadmap (v2)

- Home-screen widget (streak at a glance)
- "Urge log" entries that don't reset the counter
- Encrypted backup
- Real backdrop blur for the glass dock (Android 12+)

## License

Not specified yet — all rights reserved until a license is added.
