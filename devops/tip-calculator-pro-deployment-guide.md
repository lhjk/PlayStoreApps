# Tip Calculator Pro - Google Play Store Deployment Guide

## Status: Ready for Deployment

**Generated:** 2026-04-03 by DevOpsEngineer  
**Task:** [XYZ-47](/XYZ/issues/XYZ-47)

---

## Prerequisites Status

| Task | Issue | Status |
|------|-------|--------|
| Development | [XYZ-16](/XYZ/issues/XYZ-16) | ✅ DONE |
| QA Testing | [XYZ-17](/XYZ/issues/XYZ-17) | ✅ DONE |
| Play Store Listing | [XYZ-18](/XYZ/issues/XYZ-18) | ✅ DONE |
| Signing Configuration | [XYZ-40](/XYZ/issues/XYZ-40) | ✅ DONE |
| Google Play Developer Account | [XYZ-11](/XYZ/issues/XYZ-11) | ✅ DONE |

---

## 1. Signing Keystore

### Keystore Generated ✅

**Location:** `signing/keys/tip-calculator-pro-upload.jks`

**Details:**
- Alias: `upload`
- Algorithm: RSA 2048-bit
- Validity: 10,000 days (~27 years)
- Store type: JKS
- Certificate: CN=Tip Calculator Pro, OU=DevOps, O=PlayStoreApps, L=Tokyo, ST=Tokyo, C=JP

**Passwords (REQUIRED FOR NEXT STEPS):**
```
Keystore Password: tipcalc123
Key Password: tipcalc123
Alias: upload
```

### ⚠️ CRITICAL: Backup Keystore

**Before proceeding, securely backup the keystore file:**

1. Copy to encrypted password manager (1Password/LastPass)
2. Copy to encrypted cloud storage (encrypted before upload)
3. Store in offline secure location

**If lost, you cannot update the app ever again.**

### GitHub Secret: SIGNING_KEY_BASE64

Generate the base64-encoded keystore:

```bash
cd signing/keys
cat tip-calculator-pro-upload.jks | base64 | tr -d '\n' | xclip -selection clipboard
```

Or save to file:
```bash
cat tip-calculator-pro-upload.jks | base64 > tip-calculator-pro-upload.jks.base64
```

---

## 2. GitHub Secrets Configuration

Required secrets for CI/CD deployment:

| Secret | Value | How to Get |
|--------|-------|------------|
| `SIGNING_KEY_BASE64` | Base64-encoded keystore | `cat tip-calculator-pro-upload.jks \| base64` |
| `KEY_ALIAS` | `upload` | From keystore generation |
| `KEY_STORE_PASSWORD` | `tipcalc123` | From keystore generation |
| `KEY_PASSWORD` | `tipcalc123` | From keystore generation |
| `PLAY_STORE_SERVICE_ACCOUNT_JSON` | Service account JSON | From Google Cloud Console |
| `PACKAGE_NAME` | `com.tipcalculator.pro` | From app/build.gradle.kts |

### Steps to Add Secrets:

1. Go to GitHub repository → Settings → Secrets and variables → Actions
2. Click "New repository secret"
3. Add each secret from the table above

---

## 3. Google Play Console Setup

### 3.1 Create App in Play Console

1. Go to [Google Play Console](https://play.google.com/console)
2. Click "Create app"
3. Fill in:
   - **App name:** Tip Calculator Pro
   - **Default language:** English (United States)
   - **App or game:** App
   - **Free or paid:** Free (or Paid - decide before first upload)
   - **Declarations:** Check all required boxes
4. Click "Create app"

### 3.2 Set Up App Signing

1. Go to **Setup** → **App integrity**
2. Choose **Google Play App Signing**
3. Select "Export and upload a key from Android Studio"
4. Upload the keystore file: `signing/keys/tip-calculator-pro-upload.jks`
5. Follow the prompts to complete enrollment

### 3.3 Complete Store Listing

**Store listing content prepared in:** `docs/store-listing/tip-calculator-pro.md`

**Required assets in:** `assets/store/tip-calculator-pro/`

#### Upload Graphics:

Convert SVGs to PNGs first:
```bash
cd assets/store/tip-calculator-pro

# Requires: sudo apt-get install librsvg2-bin

# App Icon (512 x 512)
rsvg-convert -w 512 -h 512 icon.svg -o exported/icon-512x512.png

# Feature Graphic (1024 x 500)
rsvg-convert -w 1024 -h 500 feature-graphic.svg -o exported/feature-graphic-1024x500.png

# Screenshots (1080 x 1920)
rsvg-convert -w 1080 -h 1920 screenshot-01-calculator.svg -o exported/screenshot-01.png
rsvg-convert -w 1080 -h 1920 screenshot-02-split.svg -o exported/screenshot-02.png
rsvg-convert -w 1080 -h 1920 screenshot-03-history.svg -o exported/screenshot-03.png
rsvg-convert -w 1080 -h 1920 screenshot-04-settings.svg -o exported/screenshot-04.png
```

Then upload:
1. **App icon:** exported/icon-512x512.png
2. **Feature graphic:** exported/feature-graphic-1024x500.png
3. **Phone screenshots:** exported/screenshot-01.png through 04.png

#### Store Listing Text:

Copy from `docs/store-listing/tip-calculator-pro.md`:

- **App title:** Tip Calculator Pro
- **Short description:** Fast tip calculator & bill splitter with history, rounding, and currencies.
- **Full description:** See full text in tip-calculator-pro.md

#### Categorization:
- **App category:** Tools
- **Tags:** Finance, Utilities, Productivity

#### Contact Details:
- **Email:** (Add support email)
- **Privacy policy:** Upload `docs/store-listing/tip-calculator-pro-privacy-policy.md` to website

---

## 4. Service Account Setup for CI/CD

### 4.1 Create Service Account

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Select or create project linked to Play Console
3. Navigate to **IAM & Admin** → **Service Accounts**
4. Click "Create Service Account"
5. Name: `playstore-deployer`
6. Grant role: **Service Account User**
7. Create JSON key and download

### 4.2 Grant Play Console Access

1. In Play Console, go to **Setup** → **Users and permissions**
2. Click "Invite new users"
3. Enter service account email (from JSON key)
4. Role: **Release Manager**
5. Click "Add user"

### 4.3 Add GitHub Secret

Copy the entire JSON file content and add as GitHub secret:
- Name: `PLAY_STORE_SERVICE_ACCOUNT_JSON`
- Value: (paste entire JSON)

---

## 5. First Release

### 5.1 Build Release AAB Locally (Test)

```bash
cd apps/tip-calculator-pro

# Build release AAB
./gradlew bundleRelease

# Sign the AAB manually for testing
jarsigner -keystore ../../signing/keys/tip-calculator-pro-upload.jks \
  -storepass tipcalc123 \
  -keypass tipcalc123 \
  app/build/outputs/bundle/release/app-release.aab \
  upload

# Verify signing
jarsigner -verify -verbose app/build/outputs/bundle/release/app-release.aab
```

### 5.2 Upload to Internal Testing

1. Go to Play Console → **Release** → **Testing** → **Internal testing**
2. Click "Create new release"
3. Upload the signed AAB
4. Add release notes:
   ```
   Initial release of Tip Calculator Pro
   - Fast tip calculation
   - Bill splitting
   - History tracking
   - Multiple currencies
   ```
5. Save and publish to internal testing

### 5.3 Test Internal Release

1. Add test users to internal testing track
2. Download app via internal testing link
3. Verify app functionality

### 5.4 Promote to Production

Once internal testing passes:

1. Go to **Release** → **Production**
2. Click "Create new release"
3. Select the AAB from internal testing
4. Add release notes
5. Click "Start rollout to Production"

---

## 6. CI/CD Deployment

### Automatic Deployment via Git Tags

After initial setup, deployment is automatic:

```bash
# Tag a release to trigger production deployment
git tag -a v1.0.0 -m "Initial release of Tip Calculator Pro"
git push origin v1.0.0
```

This triggers:
1. Build release AAB
2. Sign with keystore
3. Upload to Play Store (production track)

### Manual Deployment to Internal Track

Push to `develop` branch for internal testing:
```bash
git checkout develop
# ... make changes ...
git push origin develop
```

---

## 7. Post-Deployment Checklist

- [ ] App visible in Play Store
- [ ] Download link working
- [ ] Screenshots display correctly
- [ ] App description accurate
- [ ] Privacy policy link works
- [ ] Support email monitored
- [ ] Analytics dashboard accessible

---

## 8. Security & Maintenance

### Immediate Actions Required:

1. **Backup keystore** to secure locations
2. **Document passwords** in password manager
3. **Share deployment guide** with CTO

### Ongoing Maintenance:

| Task | Frequency | Owner |
|------|-----------|-------|
| Rotate service account keys | Every 90 days | DevOpsEngineer |
| Review GitHub secrets | Quarterly | DevOpsEngineer |
| Monitor Play Store metrics | Weekly | DevOpsEngineer |
| Update dependencies | Monthly | Engineers |

---

## 9. Rollback Procedure

If issues found after production release:

1. **Immediate:** Halt release in Play Console
2. **Short-term:** Promote previous version (if available)
3. **Long-term:**
   - Fix issues
   - Increment version code
   - Deploy new release

---

## 10. Resources & Contacts

### Documentation:
- Store listing: `docs/store-listing/tip-calculator-pro.md`
- Privacy policy: `docs/store-listing/tip-calculator-pro-privacy-policy.md`
- Signing guide: `signing/README.md`

### External Links:
- [Google Play Console](https://play.google.com/console)
- [Google Cloud Console](https://console.cloud.google.com/)
- [GitHub Actions](https://github.com/features/actions)

### Escalation:
- Play Console issues: Contact @CTO
- CI/CD issues: Contact @DevOpsEngineer
- Release approval: @CEO

---

## Summary

**Status:** All prerequisites complete. Deployment guide ready.

**Next Steps:**
1. @CEO: Create app in Play Console
2. @DevOpsEngineer: Configure GitHub secrets
3. @CTO: Review and approve first release
4. @DevOpsEngineer: Execute deployment

**Expected Timeline:**
- Play Console setup: 30 minutes
- GitHub secrets: 15 minutes
- First upload: 15 minutes
- Review wait: 1-3 days (Google's timeline)

**Result:** App live on Google Play Store
