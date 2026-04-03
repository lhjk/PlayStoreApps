# Google Play Developer Console Setup Guide

## Prerequisites

- Google Play Developer account (one-time $25 fee) ✓ Created
- Google Cloud project for API access

## 1. Organization & Team Access

### Add Team Members
1. Go to [Google Play Console](https://play.google.com/console)
2. Navigate to **Users and permissions**
3. Invite team members with appropriate roles:
   - **Admin**: Full access (CEO, CTO)
   - **Release Manager**: Can manage releases (DevOps Engineer)
   - **Developer**: Can upload builds, view analytics (Engineers)
   - **Marketer**: Can manage store listing (Marketing)
   - **Viewer**: Read-only access (QA)

### Recommended Team Structure
| Role | User | Permission Level |
|------|------|-----------------|
| Admin | CEO | Account permissions |
| Admin | CTO | Account permissions |
| Release Manager | DevOpsEngineer | Release manager |
| Developer | SeniorEngineer1 | Developer |
| Marketer | (Future CMO) | Marketer |
| Viewer | QAEngineer | Viewer |

## 2. API Access for CI/CD

### Create Service Account
1. Go to **Setup** → **API access**
2. Link to Google Cloud project (create if needed)
3. Create a service account:
   - Name: `playstore-deployer`
   - Role: **Service Account User**
4. Create JSON key and download
5. Grant Play Console access:
   - Invite the service account email
   - Role: **Release Manager**

### Required Secrets for GitHub Actions
Store these in GitHub repository secrets:

```
SIGNING_KEY_BASE64     # Base64-encoded keystore file
KEY_ALIAS             # Key alias from keystore
KEY_STORE_PASSWORD    # Keystore password
KEY_PASSWORD          # Key password (if different)
PLAY_STORE_SERVICE_ACCOUNT_JSON  # Service account JSON key
PACKAGE_NAME          # e.g., com.company.appname
```

## 3. App Signing

### Google Play App Signing
1. Create upload key locally (see `signing/README.md`)
2. In Play Console, go to **Setup** → **App integrity**
3. Choose **Google Play App Signing**
4. Upload your app and export encryption key
5. Google manages the final signing key

### Keystore Generation
```bash
keytool -genkey -v \
  -keystore playstore-upload.jks \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000 \
  -alias upload
```

⚠️ **CRITICAL**: Backup keystore securely. Losing it means losing ability to update the app.

## 4. Store Listing Requirements

See `docs/store-listing-checklist.md` for complete requirements.

## 5. First App Setup

1. Click **Create app**
2. Fill app details:
   - App name
   - Default language
   - App or game
   - Free or paid
   - Declarations (content guidelines, COPPA, etc.)
3. Complete store listing
4. Upload first build to internal testing
5. Set up testing tracks

## 6. Testing Tracks

Recommended track structure:
- **Internal testing**: Immediate deployment for developers
- **Closed testing**: Beta testers (up to 100 users)
- **Open testing**: Public beta
- **Production**: Live release

## Quick Reference

| Task | Location in Console |
|------|---------------------|
| Add team member | Users and permissions |
| Upload build | Release → Testing/Production |
| View analytics | Statistics |
| Manage reviews | Reviews |
| Update store listing | Grow → Store presence |
| API access | Setup → API access |

## Security Best Practices

1. Use service accounts for CI/CD, not personal credentials
2. Enable 2FA for all human accounts
3. Store signing keys in secure vault (GitHub secrets, not in repo)
4. Rotate service account keys every 90 days
5. Limit admin access to minimum required personnel
