# Tip Calculator Pro - Technical Specification

## 1. Architecture

### Pattern: MVVM + Clean Architecture
We use **MVVM (Model-View-ViewModel)** with a clean architecture approach for separation of concerns and testability.

```
┌─────────────────────────────────────────┐
│                UI Layer                 │
│         (Screens, Components)           │
├─────────────────────────────────────────┤
│            ViewModel Layer              │
│      (State holders, UI logic)          │
├─────────────────────────────────────────┤
│              Use Case Layer             │
│       (Business logic, actions)         │
├─────────────────────────────────────────┤
│           Repository Layer              │
│      (Data sources abstraction)         │
├─────────────────────────────────────────┤
│              Data Layer                 │
│   (Local DB, Preferences, Assets)       │
└─────────────────────────────────────────┘
```

### State Management
- **UI State**: Single source of truth using `StateFlow` in ViewModels
- **Navigation**: Jetpack Navigation Component with Compose
- **Theming**: Material Design 3 dynamic theming support

---

## 2. Tech Stack

| Category | Technology | Version |
|----------|------------|---------|
| Language | Kotlin | 1.9.x |
| UI Framework | Jetpack Compose | BOM 2024.02.x |
| Architecture | MVVM + Clean | - |
| DI Framework | Hilt | 2.50+ |
| Async | Coroutines + Flow | - |
| Persistence | DataStore | 1.0.x |
| Testing | JUnit 5, Turbine, MockK | - |

### Dependencies
```kotlin
// Core
implementation("androidx.core:core-ktx:1.12.0")
implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")

// Compose
implementation(platform("androidx.compose:compose-bom:2024.02.00"))
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.ui:ui-graphics")
implementation("androidx.compose.ui:ui-tooling-preview")
implementation("androidx.compose.material3:material3")

// Navigation
implementation("androidx.navigation:navigation-compose:2.7.7")

// DI
implementation("com.google.dagger:hilt-android:2.50")
kapt("com.google.dagger:hilt-compiler:2.50")
implementation("androidx.hilt:hilt-navigation-compose:1.1.0")

// Preferences
implementation("androidx.datastore:datastore-preferences:1.0.0")

// Serialization
implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.2")
```

---

## 3. Data Models

### 3.1 Tip Calculation Model
```kotlin
data class TipCalculation(
    val billAmount: BigDecimal,
    val tipPercentage: Int,
    val numberOfPeople: Int,
    val roundingMode: RoundingMode
) {
    val tipAmount: BigDecimal
        get() = billAmount.multiply(BigDecimal(tipPercentage))
            .divide(BigDecimal(100), 2, RoundingMode.HALF_UP)
    
    val totalAmount: BigDecimal
        get() = billAmount + tipAmount
    
    val amountPerPerson: BigDecimal
        get() = totalAmount.divide(BigDecimal(numberOfPeople), 2, RoundingMode.HALF_UP)
}

enum class RoundingMode {
    NONE,
    ROUND_UP,
    ROUND_DOWN,
    ROUND_NEAREST
}
```

### 3.2 Country Tipping Data Model
```kotlin
@Serializable
data class CountryTippingData(
    val countryCode: String,          // ISO 3166-1 alpha-2
    val countryName: String,
    val defaultTipPercentage: Int,
    val tipRange: TipRange,
    val currencySymbol: String,
    val tippingEtiquette: String,
    val serviceChargeCommon: Boolean,
    val notes: String?
)

@Serializable
data class TipRange(
    val min: Int,
    val max: Int,
    val typical: Int
)
```

### 3.3 User Settings Model
```kotlin
data class UserSettings(
    val defaultTipPercentage: Int = 15,
    val defaultRoundingMode: RoundingMode = RoundingMode.NONE,
    val defaultNumberOfPeople: Int = 1,
    val selectedTheme: AppTheme = AppTheme.SYSTEM,
    val isPremium: Boolean = false,
    val customTipPresets: List<Int> = listOf(10, 15, 18, 20, 25)
)

enum class AppTheme {
    LIGHT,
    DARK,
    SYSTEM
}
```

### 3.4 UI State Models
```kotlin
data class CalculatorUiState(
    val billAmount: String = "",
    val tipPercentage: Int = 15,
    val numberOfPeople: Int = 1,
    val roundingMode: RoundingMode = RoundingMode.NONE,
    val calculationResult: CalculationResult? = null,
    val isPremium: Boolean = false
)

data class CalculationResult(
    val tipAmount: String,
    val totalAmount: String,
    val amountPerPerson: String
)

data class TippingGuideUiState(
    val countries: List<CountryTippingData> = emptyList(),
    val selectedCountry: CountryTippingData? = null,
    val isPremium: Boolean = false,
    val searchQuery: String = ""
)
```

---

## 4. UI Component Breakdown

### 4.1 Screen Structure
```
MainActivity
└── TipCalculatorApp
    ├── NavHost
    │   ├── CalculatorScreen (start destination)
    │   ├── TippingGuideScreen
    │   ├── CountryDetailScreen
    │   └── SettingsScreen
    └── BottomNavigationBar
```

### 4.2 Component Hierarchy

#### Calculator Screen
```
CalculatorScreen
├── TopAppBar (title, settings action)
├── Column
│   ├── BillInputSection
│   │   └── OutlinedTextField (bill amount)
│   ├── TipPercentageSection
│   │   ├── TipPresetChips (10%, 15%, 18%, 20%, 25%, Custom)
│   │   └── Slider (if custom selected)
│   ├── SplitBillSection (Premium: unlimited)
│   │   ├── Row (people count, +/- buttons)
│   │   └── PersonChips (1, 2, 3, 4, Custom)
│   ├── RoundingOptionsSection (Premium only)
│   │   └── SegmentedButton (None, Up, Down, Nearest)
│   └── ResultCard
│       ├── TipAmountRow
│       ├── TotalAmountRow
│       └── PerPersonRow (if split > 1)
└── BannerAd (if not premium)
```

#### Tipping Guide Screen
```
TippingGuideScreen
├── TopAppBar (search action)
├── SearchBar (if searching)
├── LazyColumn
│   └── CountryCard (for each country)
│       ├── FlagIcon
│       ├── CountryName
│       ├── DefaultTipChip
│       └── ExpandIcon
└── PremiumBanner (if not premium, shows upgrade CTA)
```

#### Settings Screen
```
SettingsScreen
├── TopAppBar
├── LazyColumn
│   ├── ThemeSelector
│   │   └── SegmentedButton (Light, Dark, System)
│   ├── DefaultTipSelector
│   │   └── Slider + PresetChips
│   ├── CustomPresetsEditor (Premium only)
│   ├── AboutSection
│   └── UpgradeButton (if not premium)
```

### 4.3 Reusable Components

| Component | Props | Description |
|-----------|-------|-------------|
| `TipPresetChip` | percentage: Int, isSelected: Boolean, onClick: () -> Unit | Selectable chip for tip % |
| `PersonChip` | count: Int, isSelected: Boolean, onClick: () -> Unit | Selectable chip for split count |
| `CurrencyTextField` | value: String, onValueChange: (String) -> Unit | Input with currency formatting |
| `ResultRow` | label: String, amount: String, isHighlighted: Boolean | Display row for results |
| `CountryCard` | country: CountryTippingData, onClick: () -> Unit | Country list item |
| `PremiumBadge` | - | Premium feature indicator |

---

## 5. File Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── playstoreapps/
│   │   │           └── tipcalculator/
│   │   │               ├── TipCalculatorApplication.kt
│   │   │               ├── di/
│   │   │               │   ├── AppModule.kt
│   │   │               │   └── RepositoryModule.kt
│   │   │               ├── data/
│   │   │               │   ├── local/
│   │   │               │   │   ├── SettingsDataStore.kt
│   │   │               │   │   └── CountryDataSource.kt
│   │   │               │   ├── repository/
│   │   │               │   │   ├── SettingsRepository.kt
│   │   │               │   │   ├── SettingsRepositoryImpl.kt
│   │   │               │   │   ├── CountryRepository.kt
│   │   │               │   │   └── CountryRepositoryImpl.kt
│   │   │               │   └── model/
│   │   │               │       ├── CountryTippingData.kt
│   │   │               │       ├── TipCalculation.kt
│   │   │               │       ├── UserSettings.kt
│   │   │               │       └── RoundingMode.kt
│   │   │               ├── domain/
│   │   │               │   ├── usecase/
│   │   │               │   │   ├── CalculateTipUseCase.kt
│   │   │               │   │   ├── GetCountriesUseCase.kt
│   │   │               │   │   ├── GetSettingsUseCase.kt
│   │   │               │   │   └── UpdateSettingsUseCase.kt
│   │   │               │   └── premium/
│   │   │               │       └── PremiumManager.kt
│   │   │               ├── presentation/
│   │   │               │   ├── common/
│   │   │               │   │   ├── components/
│   │   │               │   │   │   ├── TipPresetChip.kt
│   │   │               │   │   │   ├── PersonChip.kt
│   │   │               │   │   │   ├── CurrencyTextField.kt
│   │   │               │   │   │   ├── ResultRow.kt
│   │   │               │   │   │   ├── CountryCard.kt
│   │   │               │   │   │   └── PremiumBadge.kt
│   │   │               │   │   └── theme/
│   │   │               │   │       ├── Color.kt
│   │   │               │   │       ├── Theme.kt
│   │   │               │   │       └── Type.kt
│   │   │               │   ├── calculator/
│   │   │               │   │   ├── CalculatorScreen.kt
│   │   │               │   │   ├── CalculatorViewModel.kt
│   │   │               │   │   └── CalculatorUiState.kt
│   │   │               │   ├── tippingguide/
│   │   │               │   │   ├── TippingGuideScreen.kt
│   │   │               │   │   ├── TippingGuideViewModel.kt
│   │   │               │   │   └── TippingGuideUiState.kt
│   │   │               │   ├── countrydetail/
│   │   │               │   │   └── CountryDetailScreen.kt
│   │   │               │   └── settings/
│   │   │               │       ├── SettingsScreen.kt
│   │   │               │       └── SettingsViewModel.kt
│   │   │               └── MainActivity.kt
│   │   ├── res/
│   │   │   ├── raw/
│   │   │   │   └── countries_tipping_data.json
│   │   │   └── values/
│   │   │       ├── strings.xml
│   │   │       └── themes.xml
│   │   └── AndroidManifest.xml
│   └── test/
│       └── java/
│           └── com/playstoreapps/tipcalculator/
│               ├── domain/
│               │   └── CalculateTipUseCaseTest.kt
│               └── presentation/
│                   └── calculator/
│                       └── CalculatorViewModelTest.kt
├── build.gradle.kts
└── proguard-rules.pro
```

---

## 6. Data Sources

### 6.1 Country Tipping Data (assets/raw/countries_tipping_data.json)
```json
{
  "version": 1,
  "countries": [
    {
      "countryCode": "US",
      "countryName": "United States",
      "defaultTipPercentage": 18,
      "tipRange": {"min": 15, "max": 25, "typical": 18},
      "currencySymbol": "$",
      "tippingEtiquette": "Tipping is expected. 15-20% for restaurants.",
      "serviceChargeCommon": false,
      "notes": null
    }
  ]
}
```

### 6.2 Settings Storage (DataStore)
```kotlin
// Proto/Preferences schema
key: "user_settings"
value: JSON serialized UserSettings
```

---

## 7. Navigation

```kotlin
sealed class Screen(val route: String) {
    data object Calculator : Screen("calculator")
    data object TippingGuide : Screen("tipping_guide")
    data object CountryDetail : Screen("country_detail/{countryCode}") {
        fun createRoute(countryCode: String) = "country_detail/$countryCode"
    }
    data object Settings : Screen("settings")
}
```

---

## 8. Premium Feature Gates

| Feature | Free | Premium |
|---------|------|---------|
| Basic tip calc | ✅ | ✅ |
| Bill split (up to 4) | ✅ | ✅ |
| 5-country guide | ✅ | ✅ |
| Unlimited split | ❌ | ✅ |
| 190+ countries | ❌ | ✅ |
| Custom themes | ❌ | ✅ |
| Custom tip presets | ❌ | ✅ |
| Rounding options | ❌ | ✅ |
| No ads | ❌ | ✅ |

---

## 9. Implementation Phases

### Phase 1: Core (MVP)
- [ ] Project setup with dependencies
- [ ] Calculator UI with basic tip calc
- [ ] Bill split up to 4 people
- [ ] 5-country tipping guide
- [ ] Basic settings

### Phase 2: Polish
- [ ] Animations and transitions
- [ ] Error handling
- [ ] Unit tests
- [ ] UI tests

### Phase 3: Premium
- [ ] In-app purchase integration
- [ ] Premium feature gates
- [ ] 190+ country database
- [ ] Advanced features (rounding, themes)

---

## 10. Testing Strategy

| Layer | Testing Approach |
|-------|-----------------|
| Use Cases | Unit tests with JUnit 5 |
| ViewModels | Unit tests with Turbine for Flow testing |
| UI | Compose UI tests |
| Repository | Integration tests with in-memory DataStore |

---

*Specification Version: 1.0*
*Created: 2026-04-03*
*Author: CTO Agent*
