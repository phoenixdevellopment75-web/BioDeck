<div align="center">

# BioDeck

**Material 3 Expressive Biology Learning, Structured Revision & Focus Companion**

[![Multiplatform Build CI](https://github.com/phoenixdevellopment75-web/BioDeck/actions/workflows/android.yml/badge.svg?branch=beta-1)](https://github.com/phoenixdevellopment75-web/BioDeck/actions/workflows/android.yml)
[![License: GPL-3.0](https://img.shields.io/badge/License-GPL%20v3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0)

</div>

BioDeck is a cross-platform study companion engineered with Kotlin Multiplatform and Jetpack / Compose Multiplatform following the **Material 3 Expressive (Material You)** design guidelines. It combines curriculum-aligned biology revision notes sourced from `bio.libretexts.org`, distraction-free reading with an integrated study Pomodoro timer, a custom practice test engine with instant feedback and timed exam modes, automatic error-log remediation, and detailed mastery analytics.

---

## Key Features

- **Material 3 Expressive UI & Physics:** Fluid spring animations, dynamic tonal palettes (sage, cream, soft lilac, ice blue), and shape morphing without synthetic gradients.
- **Onboarding & Personalization:** Streamlined first-launch setup with username personalization and study goal configuration.
- **Curriculum & Offline Content Sync:** Structured biology lessons, summaries, and verified practice questions sourced from `bio.libretexts.org`, cached locally for seamless offline study.
- **Distraction-Free Reading Mode:** Adjustable typography, line spacing, paper themes (Light, Sepia, Dark), progress tracking, and a floating pill toolbar with integrated focus countdown.
- **Integrated Pomodoro Focus Engine:** Ambient timer controls, topic tagging, customizable work/break intervals, and study session logging tied directly to biology units.
- **Custom Practice Engine:**
  - Topic and chapter filtering
  - Flexible question counts
  - Timed Exam Mode vs. Immediate Feedback Tutor Mode
  - Full answer explanations and bookmarking
  - Error-log review system with targeted re-practice for missed questions
- **Analytics & Mastery Reports:** Real-time study time breakdown by biology system, question accuracy trends, daily study streaks, and biological systems mastery tracking.

---

## Architecture & Technology Stack

- **UI Framework:** Compose Multiplatform (Android & Desktop) with Material 3 Expressive
- **Dependency Injection:** Koin
- **Database & Persistence:** AndroidX Room with SQLite
- **Dynamic Theming:** MaterialKolor & Material 3 Expressive Shapes
- **Data Visualization:** Vico Multiplatform Charting
- **Build System:** Gradle 9.7 with Kotlin 2.4 & Java 25 / 17

---

## Building from Source

### Prerequisites
- JDK 25 or 21 (Temurin recommended)
- Android SDK (compileSdk 37) for Android targets
- Git

### Build Instructions

```bash
# Clone the repository
git clone https://github.com/phoenixdevellopment75-web/BioDeck.git
cd BioDeck

# Switch to the beta-1 branch
git checkout beta-1

# Compile shared multiplatform module
./gradlew :shared:compileKotlinJvm

# Run multiplatform test suite
./gradlew :shared:allTests :shared:testAndroidHostTest

# Build Android Debug APK
./gradlew assembleFossDebug

# Run Desktop App
./gradlew :desktopApp:run
```

---

## License

BioDeck is licensed under the [GNU General Public License v3.0](LICENSE).
