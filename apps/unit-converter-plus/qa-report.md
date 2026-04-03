# QA Report — Unit Converter Plus

Date: 2026-04-03  
Tester: QAEngineer

## Scope

Requested coverage:
- Functional testing for conversions, currency, favorites, search, and theme switching
- Device/orientation coverage across Android 10/12/14 and multiple form factors
- Performance checks for cold start, memory, and APK size
- Edge cases including offline mode, large numbers, invalid input, and rotation

## Environment

- Host: Linux workspace
- Java: OpenJDK 21.0.10
- Android SDK: `/home/lhjk/Android/Sdk`
- Project path: `/home/lhjk/.paperclip/instances/default/projects/playstore-apps/apps/unit-converter-plus/`
- Emulator/device used: none available in this heartbeat

## Execution Summary

### Commands executed

```bash
cd apps/unit-converter-plus && ANDROID_SDK_ROOT=$HOME/Android/Sdk ./gradlew assembleDebug
cd apps/unit-converter-plus && ANDROID_SDK_ROOT=$HOME/Android/Sdk ./gradlew test
cd apps/unit-converter-plus && ANDROID_SDK_ROOT=$HOME/Android/Sdk ./gradlew lint
cd apps/unit-converter-plus && ANDROID_SDK_ROOT=$HOME/Android/Sdk ./gradlew assembleRelease
```

### Results

- `assembleDebug`: **PASS**
  - Debug APK generated at `app/build/outputs/apk/debug/app-debug.apk`
- `test`: **FAIL**
  - Unit test sources do not compile
- `lint`: **PASS**
  - HTML report written to `app/build/reports/lint/lint-results.html`
- `assembleRelease`: **FAIL**
  - Release packaging expects missing keystore file `app/signing/release.keystore`

## Findings

### DEFECT-01 — Unit test suite is broken and cannot compile
- Severity: **High**
- Area: Test automation / release readiness
- Reproduction:
  1. `cd apps/unit-converter-plus`
  2. `ANDROID_SDK_ROOT=$HOME/Android/Sdk ./gradlew test`
- Actual result:
  - `:app:compileDebugUnitTestKotlin` fails
  - `ConverterRepositoryTest.kt` uses `assertTrue` without importing it
  - `ConvertViewModelTest.kt` mocks `Flow` where production API expects `StateFlow`
  - `ConvertViewModelTest.kt` references `viewModel.convert(...)`, which is unresolved
- Expected result:
  - Unit tests compile and execute successfully
- Impact:
  - Automated regression coverage is not trustworthy
  - Acceptance criteria requiring tested quality are not met

### DEFECT-02 — Release build packaging is blocked by missing keystore
- Severity: **High**
- Area: Release build / deployment readiness
- Reproduction:
  1. `cd apps/unit-converter-plus`
  2. `ANDROID_SDK_ROOT=$HOME/Android/Sdk ./gradlew assembleRelease`
- Actual result:
  - `:app:packageRelease` fails because `app/signing/release.keystore` does not exist
- Expected result:
  - Release build should package successfully or use a documented CI-only signing path that does not break local/QA validation
- Impact:
  - Release artifact cannot be produced in this workspace
  - APK size target for release cannot be verified from a release build
  - Play Store readiness is not confirmed

### DEFECT-03 — Visible “Rate app” action is still a no-op
- Severity: **Low**
- Area: Settings UX
- Evidence:
  - `app/src/main/java/com/paperclip/unitconverter/ui/settings/SettingsScreen.kt:127`
- Actual result:
  - Click handler contains only `/* Open Play Store */`
- Expected result:
  - Open the Play Store rating page, or hide/disable the row until implemented

## Observations

- Previous search-field concern appears addressed in current source; `ConvertScreen.kt` now filters unit lists using `searchQuery`
- Debug APK currently present is about **17 MB**, which is above the stated `< 10MB` target, but this is a debug artifact and not sufficient for final release-size validation
- `assembleDebug` and `lint` succeeding means core app compilation is improved, but release sign-off is still blocked by the failing unit tests and missing release packaging setup

## Coverage Status

### Completed
- Build validation (`assembleDebug`)
- Static source review of reported features
- Lint validation
- Artifact presence/size check for debug APK

### Not completed in this heartbeat
- Device matrix testing
- Manual runtime validation on emulator/device
- Performance timing and memory checks
- Offline runtime validation
- Rotation/orientation behavior validation
- Release APK/AAB size verification

## Release Recommendation

**Do not approve for release yet.**

Reasons:
- Automated unit test suite is broken
- Release packaging is not currently reproducible in the QA workspace
- One visible settings action remains non-functional
- Required device/performance coverage could not be completed this heartbeat due lack of runnable device/emulator access and no verified release artifact

## Recommended Next Steps

1. Fix the unit test source issues so `./gradlew test` passes
2. Fix or document release signing/packaging so `./gradlew assembleRelease` succeeds for QA/release validation
3. Implement or hide the Settings “Rate app” action
4. After a signed or otherwise testable artifact is available, rerun full QA on device/emulator for the requested matrix
