# Phase 1 — Foundation

## Included
- Android Gradle project with Kotlin DSL and version catalog.
- Kotlin + Jetpack Compose + Material 3.
- Dynamic color on Android 12+, dark theme and AMOLED-black theme support in the theme API.
- Five-tab Compose Navigation shell: Clean, Files, Apps, Stats, Settings.
- Permission onboarding with plain-language explanations and actions for Usage Access,
  notifications and user-selected SAF folder access.
- Privacy-first manifest: no INTERNET permission and no analytics dependencies.

## Verify
1. Open the repository root in Android Studio.
2. Use JDK 17 and install Android SDK Platform 35.
3. Sync Gradle.
4. Run the app on API 26 or newer.
5. Confirm onboarding appears, test the Usage Access and folder-picker links,
   then continue to the five-tab shell.
6. Inspect the merged manifest and confirm no INTERNET permission is present.

## Deliberate Phase 1 limits
- No cleaner action is implemented yet.
- Usage Access is explained and linked but storage measurement arrives in Phase 2.
- The accessibility service is not declared until the automation engine is implemented.
- SAF selection is persisted by Android but not yet consumed by a scanner.
- Bottom-tab destinations are foundation screens, not finished feature screens.
