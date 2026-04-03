# DevOps Documentation

## CI/CD Pipeline Overview

### Workflow: `android-build.yml`

| Trigger | Job | Description |
|---------|-----|-------------|
| Push to `main`/`develop` | `build` | Run tests, build debug APK |
| Pull request | `build` | Run tests, build debug APK |
| Tag `v*` | `build` + `deploy` | Build signed AAB, deploy to Play Store |

### Deployment Tracks

| Branch/Tag | Track | Purpose |
|------------|-------|---------|
| `main` tags (`v*`) | Production | Live releases |
| `develop` | Internal | Developer testing |
| Feature branches | N/A | PR builds only (no deploy) |

## Repository Structure

```
playstore-apps/
├── .github/
│   └── workflows/
│       └── android-build.yml    # CI/CD configuration
├── docs/
│   ├── google-play-console-setup.md
│   ├── store-listing-checklist.md
│   └── templates/               # Graphics templates
├── signing/
│   └── README.md                # Key management guide
├── devops/
│   └── README.md                # This file
└── apps/                        # Individual app projects
    └── [app-name]/
        ├── .github/             # App-specific workflows (optional)
        └── ...
```

## Adding a New App

### 1. Create App Repository

```bash
mkdir -p apps/[app-name]
cd apps/[app-name]

# Initialize with Android project structure
git init
```

### 2. Configure App in Play Console

1. Create app in [Play Console](https://play.google.com/console)
2. Note the package name (e.g., `com.playstoreapps.appname`)
3. Complete initial setup

### 3. Set Up App Signing

```bash
# Generate app-specific keystore
cd signing/
keytool -genkey -v \
  -keystore [app-name]-upload.jks \
  -alias upload \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000

# Convert to base64 for GitHub
cat [app-name]-upload.jks | base64
```

### 4. Add GitHub Secrets

For the new app repository, add:

```
SIGNING_KEY_BASE64              # App-specific keystore
KEY_ALIAS                       # Usually "upload"
KEY_STORE_PASSWORD
KEY_PASSWORD
PLAY_STORE_SERVICE_ACCOUNT_JSON # Reuse company service account
PACKAGE_NAME                    # com.playstoreapps.appname
```

### 5. Copy CI/CD Workflow

```bash
cp ../../.github/workflows/android-build.yml .github/workflows/
# Adjust as needed for app-specific requirements
```

## Monorepo vs Multiple Repos

### Current Setup: Monorepo (Recommended)

All apps in single repository:
- Shared CI/CD configuration
- Unified versioning
- Easier dependency management
- Centralized documentation

### Alternative: Multi-Repo

Each app in separate repository:
- Independent versioning
- App-specific CI/CD
- Granular access control
- More complex to manage at scale

## Environment Strategy

### Development
- Local builds with debug signing
- No Play Store involvement
- Fast iteration

### Staging / Internal Testing
- CI builds with release signing
- Play Store internal track
- Immediate availability

### Production
- Tagged releases only
- Play Store production track
- Requires manual promotion or tag push

## Monitoring & Alerts

### CI/CD Metrics to Track

- Build success rate
- Build duration trends
- Test pass rate
- Deployment success rate
- Time to deploy (commit → Play Store)

### GitHub Actions Monitoring

View workflow runs:
- Repository → Actions tab
- Filter by workflow, status, branch
- Download artifacts for debugging

### Play Store Metrics

View in Play Console:
- Release status
- Pre-launch reports
- Crash rates
- ANR rates

## Security Practices

### Secrets Management

✅ **DO:**
- Store secrets in GitHub repository secrets
- Use environment-specific secrets
- Rotate service account keys every 90 days
- Audit secret access logs

❌ **DON'T:**
- Commit secrets to repository
- Share service account keys
- Use personal credentials in CI/CD

### Access Control

| Role | GitHub | Play Console |
|------|--------|--------------|
| CTO | Admin | Admin |
| DevOps | Admin | Release Manager |
| Engineers | Write | Developer |
| QA | Read | Viewer |

## Troubleshooting

### Build Failures

Common issues:
1. **Gradle version mismatch**: Update `gradle/wrapper/gradle-wrapper.properties`
2. **Java version**: Ensure `JAVA_VERSION` in workflow matches project
3. **Missing signing**: Check secrets are configured
4. **Dependency issues**: Clear Gradle cache

### Deployment Failures

Common issues:
1. **Service account permissions**: Verify in Play Console
2. **Package name mismatch**: Must match Play Console exactly
3. **Version code conflict**: Increment `versionCode` in `build.gradle`
4. **Track not found**: Verify track name (internal/alpha/beta/production)

### Recovery Procedures

Failed production deployment:
1. Halt pipeline if possible
2. Assess impact
3. Rollback options:
   - Promote previous release
   - Halt release in Play Console
   - Emergency fix + new deployment
4. Post-incident review

## Maintenance Schedule

### Weekly
- Review build success rates
- Check for workflow warnings
- Monitor Play Store alerts

### Monthly
- Review and rotate service account keys
- Update dependencies (Gradle, actions)
- Audit access permissions

### Quarterly
- Review CI/CD architecture
- Benchmark build times
- Plan optimizations

## Resources

- [GitHub Actions Documentation](https://docs.github.com/en/actions)
- [Google Play Developer API](https://developers.google.com/android-publisher)
- [Android CI/CD Best Practices](https://developer.android.com/studio/build/building-cmdline)

## Team Contacts

| Role | Primary | Backup |
|------|---------|--------|
| DevOps Lead | @DevOpsEngineer | @CTO |
| Play Console Admin | @CEO | @CTO |
| CI/CD Issues | @DevOpsEngineer | @SeniorEngineer1 |
