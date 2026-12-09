# 1Tap Cleaner

**A privacy-first Android cleaner. Everything free. No ads. No tracking.**

- Developer: [exu-coder](https://github.com/exu-coder)
- License: GNU General Public License v3.0
- Platform: Android 8.0 (API 26) and newer
- Language: Kotlin
- UI: Jetpack Compose + Material 3

## Privacy by design

This app is designed to work fully offline. The Android manifest intentionally
contains **no INTERNET permission**. There are no advertising or analytics SDKs,
no account system, and no remote telemetry. App data, preferences and logs stay
on the device.

The app requests broad package visibility with `QUERY_ALL_PACKAGES` so it can
present an inventory of installed apps. This is used only for the app-management
features. Android may restrict some storage operations; the app must explain
those limits rather than claim a cleanup succeeded when it did not.

## Project status

The repository is being developed in ten explicit phases. Phase 1 establishes
the Android project, Material 3 theme, navigation shell and permission
onboarding. The remaining screens are foundations only; cleaning is not
implemented in this phase.

| Phase | Scope | Status |
|---|---|---|
| 1 | Project setup, theme, navigation, permissions onboarding | In progress |
| 2 | Installed app list and StorageStats | Planned |
| 3 | Accessibility cache-clearing engine and OEM profiles | Planned |
| 4 | One-tap batch cleaning and results | Planned |
| 5 | Defaults cleaner | Planned |
| 6 | File scanning and safe delete | Planned |
| 7 | Widget, alerts, Quick Settings tile, shortcuts | Planned |
| 8 | Scheduling and adaptive automation | Planned |
| 9 | Statistics, logs, backup and localization | Planned |
| 10 | Tests, CI and release builds | Planned |

## Build

Open the repository in Android Studio with JDK 17 and Android SDK Platform 35.
Allow Gradle sync, then run the `app` configuration on an Android 8.0+ device
or emulator.

Command line (after installing Android SDK and Gradle):

```bash
gradle :app:assembleDebug
```

The project uses the Gradle Kotlin DSL and a version catalog at
`gradle/libs.versions.toml`.

## Permission rationale

- **Usage access** — planned for per-app cache/data/code size measurement.
- **Accessibility** — optional automation planned for Phase 3. No accessibility
  service is registered in Phase 1.
- **Query all packages** — required to enumerate installed apps.
- **Notifications** — optional alerts on Android 13 and newer.
- **Storage Access Framework** — user-selected folder access for file scanning.
- **All-files access** — not requested in Phase 1; future F-Droid/GitHub flavor
  work will keep this separate from the restricted distribution flavor.

No location, contacts, microphone, camera, or network permissions are declared.

## Important Android limitation

Ordinary third-party apps cannot silently clear another app's private cache
through a public Android API. The planned cache-clearing flow will use supported
system Settings UI automation where available and will report skipped or failed
apps honestly. It will not claim to clear data it cannot access.

## Contributing

Please include device model, Android version, OEM skin version and relevant
Settings-screen behavior when reporting an automation issue. Never include
personal files or private app data in bug reports.

## License

This project is licensed under GPL-3.0-only. See [LICENSE](LICENSE).
