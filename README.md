<div align="center">

# BioDeck

**Material 3 Expressive Biology Learning, Structured Revision & Focus Companion**

[![Multiplatform Build CI](https://github.com/phoenixdevellopment75-web/BioDeck/actions/workflows/android.yml/badge.svg?branch=beta-1)](https://github.com/phoenixdevellopment75-web/BioDeck/actions/workflows/android.yml)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.4-7F52FF.svg?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Compose Multiplatform](https://img.shields.io/badge/Compose%20Multiplatform-Android%20%7C%20Desktop-4285F4.svg?logo=jetpackcompose&logoColor=white)](https://www.jetbrains.com/lp/compose-multiplatform/)
[![Material 3 Expressive](https://img.shields.io/badge/Design-Material%203%20Expressive-4C662B.svg?logo=google&logoColor=white)](https://m3.material.io/)
[![Platform](https://img.shields.io/badge/Platforms-Android%20%7C%20Linux%20%7C%20Windows-brightgreen.svg)]()
[![License: GPL-3.0](https://img.shields.io/badge/License-GPL%20v3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0)

<p align="center">
  BioDeck is a modern, cross-platform biology learning environment built with <b>Kotlin Multiplatform</b> and <b>Compose Multiplatform</b>. Designed around Google's <b>Material 3 Expressive</b> guidelines, it integrates curriculum-aligned biology revision notes, distraction-free active reading, an intelligent study focus timer, custom practice exams with real-time remediation, and mastery analytics.
</p>

</div>

---

## Table of Contents

- [Overview](#overview)
- [Key Features](#key-features)
  - [Structured Biology Curriculum](#-structured-biology-curriculum)
  - [Distraction-Free Reading Mode](#-distraction-free-reading-mode)
  - [Integrated Study & Focus Timer](#-integrated-study--focus-timer)
  - [Custom Practice & Remediation Engine](#-custom-practice--remediation-engine)
  - [Mastery Analytics & Performance Trends](#-mastery-analytics--performance-trends)
  - [Material 3 Expressive Aesthetics & Physics](#-material-3-expressive-aesthetics--physics)
- [Curriculum Coverage](#curriculum-coverage)
- [Architecture & Tech Stack](#architecture--tech-stack)
- [Repository Structure](#repository-structure)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Clone & Setup](#clone--setup)
  - [Building & Running](#building--running)
  - [Packaging Releases](#packaging-releases)
- [Testing](#testing)
- [Contributing](#contributing)
- [License](#license)

---

## Overview

Mastering biological sciences requires balancing deep conceptual reading, active recall, focused study intervals, and continuous error remediation. Many digital tools isolate these aspects into fragmented apps—flashcards in one place, textbooks in another, and timers in a third.

**BioDeck** unites these workflows into a single cohesive platform:
- **Learn:** Read structured, verified chapters complete with scientific terminology, diagrams, and customizable paper themes.
- **Focus:** Maintain cognitive flow with an ambient Pomodoro focus timer linked directly to your current biology unit.
- **Practice:** Validate comprehension through flexible practice sessions offering instant tutor rationales or timed exam simulation.
- **Remediate:** Never repeat mistakes thanks to an automated Error-Log system that tracks missed concepts and generates targeted drills.
- **Analyze:** Track mastery and time investments across every biological system with rich multiplatform charting.

---

## Key Features

### 🌿 Structured Biology Curriculum
- **Multi-Level Syllabus:** Comprehensive coverage spanning Foundational Life Science (Class 9 & 10) through Advanced Biology and College Prep (Class 11, 12, and AP Biology).
- **Verified Open Science Content:** Sourced and adapted from open scientific repositories (`bio.libretexts.org` and OpenStax K-12 Science).
- **Full Offline Availability:** All units, chapters, and question sets are cached locally via Room SQLite for study without internet connectivity.
- **Fast Content Search:** Search across units, chapters, key terms, and definitions instantly.

### 📖 Distraction-Free Reading Mode
- **Paper Reading Themes:** Seamlessly switch between Light, Sepia (warm paper for long reading sessions), and OLED Dark.
- **Customizable Typography:** Granular control over font sizing, line spacing, and typographic scales for comfortable reading.
- **Floating Pill Toolbar:** Non-intrusive floating control pill with quick access to themes, font adjustments, and reading progress.
- **Integrated Focus Countdown:** Ambient focus timer embedded directly into the reading toolbar, keeping study goals visible without leaving the text.

### ⏱️ Integrated Study & Focus Timer
- **Science-Backed Focus Cycles:** Customizable study intervals, short breaks, and long breaks designed for deep work.
- **Unit & Topic Attribution:** Tag focus sessions to specific biology units (e.g., *Genetics*, *Cellular Biology*, *Plant Physiology*) to quantify subject-level time investment.
- **Live System Integration:** Supports Android 16 Live Updates / Now Bar, persistent status bar notifications, and desktop system tray controls.
- **Fluid Visuals:** Expressive circular and linear progress indicators with organic physics and haptic feedback.

### 🎯 Custom Practice & Remediation Engine
- **Granular Test Configuration:** Filter question pools by grade level, biological system, and chapter, with flexible question counts.
- **Dual Study Modes:**
  - **Tutor Mode:** Immediate answer verification, detailed biological explanations, and concept bookmarks.
  - **Timed Exam Mode:** Simulates real-world exam conditions with a strict countdown timer and final score breakdown.
- **Automated Error Log:** Questions answered incorrectly are systematically captured in a dedicated remediation dashboard.
- **Targeted Re-Practice:** Generate custom practice quizzes composed exclusively of previously missed questions until 100% mastery is achieved.

### 📊 Mastery Analytics & Performance Trends
- **Biological Systems Breakdown:** Visual breakdown of study hours invested per biological unit.
- **Accuracy & Streak Tracking:** Monitor answer accuracy rates over time, daily study streaks, and topic retention.
- **Multiplatform Charts:** Interactive, fluid data visualizations powered by Vico Multiplatform Charting.
- **Data Portability:** Local database backup and restore functionality to keep study data safe and portable.

### 🎨 Material 3 Expressive Aesthetics & Physics
- **Dynamic Tonal Palettes:** Organic botanical color schemes (Sage, Cream, Slate Blue, Warm Rose, and Soft Lilac) generated dynamically via MaterialKolor.
- **Shape Morphing & Motion:** Organic Material 3 Expressive shapes (flowers, 7-sided cookies, 4-leaf clovers, rounded pills) with smooth spring transitions.
- **120Hz Display Optimization:** Native 120Hz high-refresh rate mode enforced on supported Android displays for ultra-smooth scrolling and animations.
- **Adaptive Layouts:** Responsive layouts optimized across mobile phones, tablets, foldables, and desktop displays.

---

## Curriculum Coverage

BioDeck organizes biological sciences into structured thematic units:

| Unit | Title | Core Topics | Recommended Level |
| :--- | :--- | :--- | :--- |
| **01** | **Cellular Biology & Biochemistry** | Cell theory, organelle structure, membrane transport, macromolecular chemistry, cellular respiration, and ATP energetics. | Class 9 / Class 11 / AP Bio |
| **02** | **Genetics & Molecular Biology** | DNA replication, transcription, translation kinetics, Mendelian inheritance, Hardy-Weinberg equilibrium, and modern gene editing. | Class 10 / Class 12 / AP Bio |
| **03** | **Evolution & Ecosystems** | Natural selection, speciation, phylogenetic cladistics, population dynamics, ecological niches, and biogeochemical cycles. | Class 10 / Class 12 / AP Bio |
| **04** | **Plant Biology & Photosynthesis** | Plant anatomy, xylem/phloem transport, light reactions, Calvin cycle, photoperiodism, and plant hormonal regulation. | Class 11 / AP Bio |
| **05** | **Human Systems & Homeostasis** | Neurobiology, cardiovascular dynamics, endocrine signaling, renal regulation, immunology, and homeostatic feedback loops. | Class 11 / Class 12 / Pre-Med |

---

## Architecture & Tech Stack

BioDeck follows modern Android & Kotlin Multiplatform development practices, adhering to **Clean Architecture** and **MVI / MVVM** patterns with Unidirectional Data Flow (UDF).

```mermaid
flowchart TD
    subgraph UI Layer ["Presentation (Compose Multiplatform)"]
        direction TB
        AppScreen["AppScreen (Scaffold & Navigation)"]
        LearnTab["Learn & Reader Screen"]
        PracticeTab["Practice & Error-Log Screen"]
        TimerTab["Focus Timer Screen"]
        AnalyticsTab["Mastery Analytics Screen"]
    end

    subgraph ViewModel Layer ["State Management (Koin & ViewModels)"]
        direction TB
        LVM["Learn & Reader ViewModels"]
        PVM["Practice & Quiz ViewModels"]
        TVM["Timer ViewModel"]
        AVM["Analytics ViewModel"]
    end

    subgraph Domain & Data Layer ["Core & Persistence (:shared)"]
        direction TB
        Repo["BiologyRepository & StateRepository"]
        RoomDB[("AndroidX Room SQLite Database")]
        DefaultData["Curated Open Science Content"]
    end

    UI Layer --> ViewModel Layer
    ViewModel Layer --> Domain & Data Layer
    Repo --> RoomDB
    Repo --> DefaultData
```

### Technology Matrix

| Component | Technology | Description |
| :--- | :--- | :--- |
| **Language** | Kotlin 2.4 | Modern, concise, null-safe language for shared multiplatform code. |
| **UI Toolkit** | Compose Multiplatform | Declarative multiplatform UI sharing 95%+ code between Android & Desktop. |
| **Design System** | Material 3 Expressive | Google's latest Material You guidelines with spring physics and tonal palettes. |
| **Dependency Injection** | Koin Multiplatform | Lightweight, pragmatic dependency injection engine. |
| **Database & Caching** | AndroidX Room Multiplatform | Robust SQLite database layer with compile-time query verification. |
| **Theming** | MaterialKolor | Dynamic palette extraction and tonal generation. |
| **Data Visualization** | Vico Multiplatform | Composable, high-performance charting library for Compose. |
| **Concurrency** | Kotlin Coroutines & Flows | Asynchronous programming with reactive StateFlow state emissions. |
| **Build Tooling** | Gradle 9.7 (Kotlin DSL) | Modern multi-project build setup with Java 25 & 21 compatibility. |

---

## Repository Structure

```
BioDeck/
├── androidApp/                     # Android target application module
│   ├── src/main/AndroidManifest.xml
│   └── src/main/java/org/biodeck/  # Android launcher, service, widget & tile setup
├── desktopApp/                     # JVM Desktop target module (Linux, Windows, macOS)
│   └── src/jvmMain/kotlin/         # Desktop window management, title bar & tray
├── shared/                         # Core Kotlin Multiplatform shared module
│   ├── src/commonMain/kotlin/
│   │   └── org/biodeck/
│   │       ├── data/biology/       # Biology models, repositories & default syllabus
│   │       ├── data/database/      # Room database entities, DAOs & migrations
│   │       ├── service/            # Study timer engine & session handlers
│   │       ├── ui/
│   │       │   ├── learn/          # Syllabus browser & chapter viewer
│   │       │   ├── reader/         # Distraction-free reading experience
│   │       │   ├── practice/       # Practice setup, active quiz & error log
│   │       │   ├── timerScreen/    # Material 3 Expressive Pomodoro timer
│   │       │   ├── analytics/      # Mastery statistics & Vico charts
│   │       │   └── theme/          # Expressive shapes, colors & typography
│   │       └── utils/              # Scientific text formatters & helpers
│   ├── src/androidMain/            # Android-specific implementations
│   └── src/jvmMain/                # Desktop-specific implementations
├── .github/workflows/              # Continuous integration & automated packaging
└── fastlane/                       # App store metadata & deployment pipelines
```

---

## Getting Started

### Prerequisites

Ensure you have the following installed on your machine:
- **JDK 21 or 25** (Eclipse Temurin recommended)
- **Android SDK** (Android API 37 compileSdk, API 35+ recommended) for Android builds
- **Git**

Verify your Java version:
```bash
java -version
```

### Clone & Setup

```bash
# Clone the repository
git clone https://github.com/phoenixdevellopment75-web/BioDeck.git
cd BioDeck

# Ensure gradlew has execution permissions (Unix / macOS)
chmod +x gradlew
```

### Building & Running

#### 1. Compile Shared Multiplatform Code
```bash
./gradlew :shared:compileKotlinJvm
```

#### 2. Run Desktop Application
```bash
# Launch the desktop app directly via Gradle
./gradlew :desktopApp:run
```

#### 3. Build Android Debug APK
```bash
# Compiles and packages the debug APK
./gradlew assembleFossDebug

# The generated APK will be located at:
# androidApp/build/outputs/apk/foss/debug/androidApp-foss-debug.apk
```

### Packaging Releases

BioDeck supports packaging standalone distribution binaries across multiple platforms:

```bash
# Build Android Signed Release APK
./gradlew assembleFossRelease

# Package Linux DEB package
./gradlew packageReleaseDeb

# Package Linux RPM package
./gradlew packageReleaseRpm

# Package Windows Executable (.exe)
./gradlew packageReleaseExe
```

---

## Testing

BioDeck maintains unit and integration test suites covering data models, Room migrations, repository functions, timer services, and UI ViewModels.

```bash
# Run all multiplatform common tests
./gradlew :shared:allTests

# Run Android host-side unit tests
./gradlew :shared:testAndroidHostTest

# Run all verification tasks across modules
./gradlew check
```

---

## Contributing

Contributions to BioDeck are welcome! Whether you are improving curriculum notes, polishing Material 3 animations, optimizing memory usage, or adding new question sets:

1. **Fork the Repository**
2. **Create a Feature Branch:**
   ```bash
   git checkout -b feature/amazing-feature
   ```
3. **Commit Your Changes:**
   ```bash
   git commit -m "feat(module): add amazing feature"
   ```
4. **Push to Your Branch:**
   ```bash
   git push origin feature/amazing-feature
   ```
5. **Open a Pull Request** describing your changes and testing steps.

---

## License

BioDeck is free software licensed under the **GNU General Public License v3.0**. You may redistribute and/or modify it under the terms of the GNU General Public License as published by the Free Software Foundation.

See the [LICENSE](LICENSE) file for full details.
