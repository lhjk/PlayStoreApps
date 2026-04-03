# Tip Calculator Pro

A clean, fast tip calculator Android app with bill splitting and international tipping guides.

## Features

### Free Version
- **Basic Tip Calculator**: Calculate tips with preset percentage buttons (10%, 15%, 18%, 20%, 25%)
- **Bill Splitting**: Split bills among up to 4 people with per-person amounts calculated automatically
- **International Tipping Guide**: Tipping customs for 5 countries:
  - 🇺🇸 United States
  - 🇬🇧 United Kingdom
  - 🇨🇦 Canada
  - 🇦🇺 Australia
  - 🇯🇵 Japan
- **Settings**: Set your default tip percentage preference
- **Material Design UI**: Clean, modern interface using Jetpack Compose
- **Works Offline**: No internet connection required

## Tech Stack

- **Platform**: Android (min SDK 24, target SDK 34)
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM with ViewModel
- **State Management**: StateFlow
- **Data Persistence**: DataStore for preferences
- **Testing**: JUnit, Robolectric

## Project Structure

```
app/src/main/java/com/paperclip/tipcalculator/
├── MainActivity.kt              # Main entry point with navigation
├── TipCalculatorApplication.kt  # Application class
├── data/
│   ├── SettingsRepository.kt    # DataStore preferences
│   └── TippingData.kt           # Country tipping information
├── ui/
│   ├── screens/
│   │   ├── CalculatorScreen.kt  # Main calculator UI
│   │   ├── TippingGuideScreen.kt # International tipping guide
│   │   └── SettingsScreen.kt    # App settings
│   └── theme/                   # Material 3 theme
├── viewmodel/
│   └── CalculatorViewModel.kt   # Calculator logic and state

test/java/com/paperclip/tipcalculator/
├── CalculatorViewModelTest.kt   # ViewModel unit tests
├── TippingDataTest.kt           # Data layer tests
└── CalculationLogicTest.kt      # Calculation unit tests
```

## Building

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- JDK 17 or later
- Android SDK 34

### Build Instructions

```bash
# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Run tests
./gradlew test
```

## Usage

1. **Calculator Tab**: Enter the bill amount, select a tip percentage, and optionally split the bill
2. **Guide Tab**: Browse tipping customs for different countries
3. **Settings Tab**: Set your preferred default tip percentage

## Architecture

The app follows the MVVM (Model-View-ViewModel) architecture pattern:

- **Model**: Data classes (`CountryTippingInfo`) and repositories (`SettingsRepository`)
- **View**: Compose UI screens that observe state from ViewModels
- **ViewModel**: `CalculatorViewModel` manages UI state and business logic

## Testing

Unit tests cover:
- Tip calculation logic
- Bill splitting calculations
- ViewModel state management
- Data validation

Run tests with:
```bash
./gradlew test
```

## License

Copyright © 2026 Paperclip. All rights reserved.

Co-Authored-By: Paperclip <noreply@paperclip.ing>
