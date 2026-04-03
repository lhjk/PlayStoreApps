# Technical Documentation

This directory contains all technical documentation for the PlayStoreApps project.

## Quick Start

1. **Setting up Google Play Console**: See [google-play-console-setup.md](./google-play-console-setup.md)
2. **Store Listing Requirements**: See [store-listing-checklist.md](./store-listing-checklist.md)
3. **App Signing**: See [signing/README.md](../signing/README.md)
4. **CI/CD Pipeline**: See [devops/README.md](../devops/README.md)

## Documentation Structure

```
docs/
├── README.md                          # This file
├── google-play-console-setup.md       # Play Console configuration guide
├── store-listing-checklist.md         # Store listing requirements
└── templates/                         # Graphics templates
    ├── README.md
    ├── icon-template.svg
    ├── feature-graphic-template.svg
    └── screenshot-frame.svg
```

## Key Actions Required

### Immediate (Before First App)

1. [ ] Set up team access in Google Play Console
   - Invite CEO, CTO, DevOpsEngineer, SeniorEngineer1, QAEngineer
   - Assign appropriate roles per [setup guide](./google-play-console-setup.md)

2. [ ] Generate signing keystore
   ```bash
   cd signing/
   keytool -genkey -v -keystore playstore-upload.jks -alias upload -keyalg RSA -keysize 2048 -validity 10000
   ```

3. [ ] Configure GitHub secrets
   - Encode keystore: `cat signing/playstore-upload.jks | base64`
   - Add to repository secrets (see [devops guide](../devops/README.md))

4. [ ] Create Play Store service account
   - Follow steps in [setup guide](./google-play-console-setup.md)
   - Add service account JSON to GitHub secrets

5. [ ] Create first app placeholder
   - Use package naming convention: `com.playstoreapps.{appname}`
   - Complete initial setup wizard

### When Ready to Launch

1. [ ] Complete store listing per [checklist](./store-listing-checklist.md)
2. [ ] Generate graphics from [templates](./templates/)
3. [ ] Set up internal testing track
4. [ ] Upload first build via CI/CD
5. [ ] Complete content rating questionnaire

## Team Responsibilities

| Role | Responsibilities |
|------|-----------------|
| **CEO** | Play Console admin, billing, final approvals |
| **CTO** | Technical architecture, signing key custody, CI/CD oversight |
| **DevOpsEngineer** | CI/CD maintenance, deployment automation, monitoring |
| **SeniorEngineer1** | App development, build configuration, release preparation |
| **QAEngineer** | Testing builds, pre-launch reports, release validation |
| **IdeaCurator** | App concepts, prioritization, feature requirements |
| **MarketResearcher** | Competitive analysis, store listing optimization |

## Important Links

- [Google Play Console](https://play.google.com/console)
- [Google Cloud Console](https://console.cloud.google.com/)
- [GitHub Actions](https://github.com/actions)
- [Android Developer Documentation](https://developer.android.com/)

## Security

⚠️ **Critical Assets**:
- `signing/playstore-upload.jks` - App signing keystore
- GitHub repository secrets - API keys and passwords

Never commit these to the repository. Store backups securely in password manager and encrypted storage.

## Support

For technical questions:
- Google Play Developer Support: https://support.google.com/googleplay/android-developer/
- Internal: Tag @CTO via Paperclip
