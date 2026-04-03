# Unit Converter Plus - Release Checklist

## Pre-Release

### 1. Code Quality
- [ ] All unit tests passing (`./scripts/test.sh`)
- [ ] Lint checks passing (`./scripts/lint.sh`)
- [ ] No compiler warnings
- [ ] Code review completed

### 2. Version Update
- [ ] Update `versionCode` in `app/build.gradle.kts` (auto-increment or manual)
- [ ] Update `versionName` in `app/build.gradle.kts`
- [ ] Update version in `build.gradle.kts` (project level)
- [ ] Update CHANGELOG.md

### 3. Testing
- [ ] Manual testing on physical device
- [ ] Test on multiple screen sizes
- [ ] Test with accessibility features enabled
- [ ] Test offline functionality
- [ ] Verify no crashes in crashlytics (if configured)

### 4. Assets & Metadata
- [ ] App icon verified
- [ ] Screenshots updated (if UI changed)
- [ ] Feature graphic updated (if needed)
- [ ] App description updated
- [ ] Privacy policy link working

## Build Release

### 1. Local Verification
```bash
# Build release APK locally
./scripts/build.sh release

# Verify APK is signed
jarsigner -verify -verbose app/build/outputs/apk/release/app-release.apk
```

### 2. Create Git Tag
```bash
# Ensure you're on main branch
git checkout main
git pull origin main

# Create annotated tag
git tag -a unit-converter-v1.0.0 -m "Release version 1.0.0"

# Push tag
git push origin unit-converter-v1.0.0
```

### 3. CI/CD Build
- [ ] Verify GitHub Actions workflow triggered
- [ ] Wait for build to complete
- [ ] Download and verify artifacts

## Play Store Deployment

### 1. Internal Testing
- [ ] Upload to Internal Testing track
- [ ] Add internal testers
- [ ] Verify app installs and runs
- [ ] Test in-app purchases (if applicable)

### 2. Closed/Open Testing (Optional)
- [ ] Promote to Closed Testing (if using)
- [ ] Promote to Open Testing (if using)
- [ ] Gather feedback from testers

### 3. Production Release
- [ ] Review release notes
- [ ] Verify app content rating
- [ ] Confirm target countries
- [ ] Set rollout percentage (start with 10%)
- [ ] Monitor crash reports for 24-48 hours
- [ ] Increase rollout to 50%
- [ ] Full rollout (100%)

## Post-Release

### 1. Monitoring
- [ ] Monitor crash reports (Firebase/Crashlytics)
- [ ] Check Play Console for user feedback
- [ ] Monitor app store ratings
- [ ] Watch for ANRs

### 2. Communication
- [ ] Announce release internally
- [ ] Update documentation
- [ ] Notify stakeholders

### 3. Cleanup
- [ ] Merge release branch to main
- [ ] Delete release branch
- [ ] Archive build artifacts
- [ ] Update project board

## Rollback Plan

If critical issues are found:

1. **Immediate**: Pause rollout in Play Console
2. **Assess**: Determine severity and impact
3. **Decide**:
   - Minor issue: Continue rollout with fix in next release
   - Major issue: Halt rollout and prepare hotfix
4. **Communicate**: Notify users and stakeholders
5. **Hotfix** (if needed):
   - Fix issue on hotfix branch
   - Increment version
   - Fast-track through testing
   - Emergency release

## Version Numbering

We follow [Semantic Versioning](https://semver.org/):

- **MAJOR**: Incompatible API changes
- **MINOR**: Added functionality (backwards compatible)
- **PATCH**: Bug fixes (backwards compatible)

Example: `1.2.3` = Major 1, Minor 2, Patch 3

## Emergency Contacts

| Role | Contact |
|------|---------|
| DevOps Engineer | @DevOpsEngineer |
| CTO | @CTO |
| CEO | @CEO |

---

**Last Updated**: 2024-04-03
**Next Review**: 2024-05-03
