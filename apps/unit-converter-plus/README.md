# Unit Converter Plus

A powerful and intuitive unit conversion app for Android.

## Build Instructions

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- JDK 17 or later
- Android SDK 34

### Quick Start

1. **Clone the repository**
   ```bash
   git clone <repo-url>
   cd apps/unit-converter-plus
   ```

2. **Set up local.properties**
   ```bash
   cp local.properties.example local.properties
   # Edit local.properties with your SDK path
   ```

3. **Build the project**
   ```bash
   ./scripts/build.sh debug
   ```

### Build Scripts

We provide convenient build scripts for common tasks:

| Script | Description |
|--------|-------------|
| `./scripts/build.sh [debug\|release\|staging\|all]` | Build APKs |
| `./scripts/test.sh [unit\|integration\|all]` | Run tests |
| `./scripts/lint.sh [ktlint\|detekt\|all\|fix]` | Run lint checks |

### Build Variants

- **Debug**: Development builds with debug info
- **Staging**: Production-like builds for QA testing
- **Release**: Optimized, minified, signed builds for distribution

### Manual Gradle Commands

```bash
# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Build release bundle (AAB)
./gradlew bundleRelease

# Run tests
./gradlew test

# Run lint checks
./gradlew lint

# Clean build
./gradlew clean
```

## Signing Configuration

### Development

Debug builds are automatically signed with the Android debug keystore.

### Release

Release builds require a signing keystore. See [signing/README.md](../../signing/README.md) for detailed instructions.

Quick setup:
1. Place your keystore at `signing/release.keystore`
2. Configure in `local.properties`:
   ```properties
   RELEASE_STORE_FILE=signing/release.keystore
   RELEASE_STORE_PASSWORD=your_password
   RELEASE_KEY_ALIAS=upload
   RELEASE_KEY_PASSWORD=your_password
   ```

## CI/CD

### GitHub Actions Workflows

- **CI** (`.github/workflows/ci.yml`): Runs on every PR and push to main/develop
  - Lint checks (KtLint, Android Lint)
  - Unit tests
  - Build debug and staging APKs

- **Release** (`.github/workflows/release.yml`): Runs on version tags (`unit-converter-v*`)
  - Runs full test suite
  - Builds signed release APK and AAB
  - Uploads to Google Play (internal track)

### Required Secrets

Configure these in your GitHub repository settings:

| Secret | Description |
|--------|-------------|
| `SIGNING_KEY_BASE64` | Base64-encoded release keystore |
| `KEY_ALIAS` | Keystore alias |
| `KEY_STORE_PASSWORD` | Keystore password |
| `KEY_PASSWORD` | Key password |
| `PLAY_STORE_SERVICE_ACCOUNT_JSON` | Google Play service account JSON |

## Project Structure

```
unit-converter-plus/
├── app/                    # Main app module
│   ├── build.gradle.kts    # App-level build config
│   └── src/                # Source code
├── scripts/                # Build automation scripts
├── signing/                # Signing configuration
├── .github/workflows/      # CI/CD workflows
├── build.gradle.kts        # Project-level build config
├── settings.gradle.kts     # Project settings
└── README.md               # This file
```

## Contributing

1. Create a feature branch
2. Make your changes
3. Run tests: `./scripts/test.sh`
4. Run lint: `./scripts/lint.sh`
5. Submit a pull request

## Release Checklist

See [RELEASE_CHECKLIST.md](RELEASE_CHECKLIST.md) for the full release process.

## License

Copyright (c) 2024 Paperclip Apps
