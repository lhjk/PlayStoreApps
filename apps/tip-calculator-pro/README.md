# Tip Calculator Pro

A clean, fast Android tip calculator with bill splitting, rounding options, and multi-currency support.

## Features

- **Tip Calculation**: Real-time calculation with percentage slider (0-30%) and quick preset buttons
- **Bill Splitting**: Split bills among 1-20 people with per-person amount display
- **History**: Persistent calculation history with Room database
- **Settings**: Customizable default tip, currency, theme, and rounding options

## Architecture

- **MVVM** with Jetpack Compose UI
- **Hilt** for dependency injection
- **Room** for local data persistence
- **DataStore** for settings/preferences

## Tech Stack

| Component | Technology |
|-----------|------------|
| Language | Kotlin 1.9.22 |
| UI | Jetpack Compose |
| Architecture | MVVM |
| DI | Hilt |
| Database | Room |
| Preferences | DataStore |
| Navigation | Compose Navigation |

## Project Structure

```
app/src/main/java/com/tipcalculator/pro/
├── data/
│   ├── local/           # Room database, DAOs, entities
│   └── repository/      # Repository implementations
├── domain/
│   ├── model/           # Data models (CalculationResult, AppSettings, etc.)
│   ├── repository/      # Repository interfaces
│   └── usecase/         # Use cases (CalculateTip, SaveCalculation)
├── di/
│   └── AppModule.kt     # Hilt DI module
└── ui/
    ├── screens/         # Calculator, History, Settings screens
    ├── theme/           # Colors, Typography, Theme
    └── viewmodel/       # ViewModels
```

## Build

```bash
./gradlew assembleDebug
```

## Tests

```bash
./gradlew test
```

Unit tests cover:
- Calculation logic (100+ test cases)
- Use cases
- ViewModel behavior
- Currency formatting

## Requirements

- Min SDK: 26
- Target SDK: 34
- Compile SDK: 34

## APK Size

Optimized for < 10MB with ProGuard/R8 enabled.
