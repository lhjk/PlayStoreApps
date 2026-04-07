# ADHD Routine Tracker — Launch Operations Status

Updated: 2026-04-07

## What is ready now
- Store metadata package exists: title, subtitle, short description, full description, keywords
- Internal-test release notes drafted in `release-notes.md`
- Privacy policy is now published at `https://lhjk.github.io/PlayStoreApps/store-listing/adhd-routine-tracker-privacy-policy.html`
- Support page is now published at `https://lhjk.github.io/PlayStoreApps/store-listing/adhd-routine-tracker-support.html`
- Feedback inbox routing plan prepared in `feedback-inbox.md`
- Week-one review schedule prepared in `week-one-review-slots.md`
- Local code verification completed in the Expo app repo: `npm test` and `npm run typecheck` passed on 2026-04-07
- Creative asset package exported in `assets/adhd-routine-tracker/` (icons, feature graphic, 6 screenshots)
- Support email confirmed in launch docs: `lhjk@rimno.net`

## What is still blocked
- No verified Android QA pass on a real build/device for reminders, backup/restore, and premium restore
- No internal-testing AAB/APK artifact was provided for upload
- Play Console access/upload step has not been executed from this workspace
- Calendar events have not been created yet

## External-access checks run on 2026-04-07
- `https://paperclip.app/` returned HTTP 200
- `https://paperclip.app/privacy/adhd-routine-tracker` and `https://paperclip.app/support/adhd-routine-tracker` were checked earlier and the server closed the connection without a valid response
- `https://rimno.net/` plus the matching privacy/support paths timed out from this workspace
- `https://lhjk.github.io/PlayStoreApps/store-listing/adhd-routine-tracker-privacy-policy.html` returns HTTP 200
- `https://lhjk.github.io/PlayStoreApps/store-listing/adhd-routine-tracker-support.html` returns HTTP 200
- Result: GitHub Pages now provides the public privacy-policy/support URLs; remaining blockers are calendar access plus QA/build clearance

## Exact access needed to finish launch ops
1. Calendar access for the release owner so the day-1/day-3/day-7 review events can be created and linked.
2. Play Console access plus the signed internal-test build once QA clears the app.

## Published public URLs
- Privacy policy: `https://lhjk.github.io/PlayStoreApps/store-listing/adhd-routine-tracker-privacy-policy.html`
- Support page: `https://lhjk.github.io/PlayStoreApps/store-listing/adhd-routine-tracker-support.html`

## Launch decision
Do not move this app into Play Console launch execution yet. The public privacy-policy/support URLs are now live, but the issue remains blocked on QA validation, a signed internal-test build, Play Console upload access, and calendar access for real review events.

## Immediate next operators
1. QA Release Lead: validate a real Android build, especially reminders, backup/restore, and premium restore.
2. Build Engineer / CTO: produce a signed internal-test build artifact suitable for Play Console upload.
3. Board owner / calendar owner: create the actual day-1/day-3/day-7 review events or grant calendar access.
4. Growth Launch Operator: once the above access and blockers clear, create the Play Console draft and attach the live review-event links using the published GitHub Pages privacy/support URLs.
