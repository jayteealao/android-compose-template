# Android Compose Template

A modern Android template with Jetpack Compose, cutting-edge libraries, and production-ready CI/CD.

## Features

- **Jetpack Compose** (1.11.0-alpha02) - Latest alpha with cutting-edge features
- **Material 3** (1.5.0-alpha11) - Modern Material Design
- **Navigation 3** (1.0.0) - Compose-first navigation
- **Detekt 2.0** with [Compose Rules](https://github.com/mrmans0n/compose-rules) - Static analysis for Compose
- **Roborazzi** - JVM-based screenshot testing
- **GitHub Actions** - CI/CD pipelines

## Quick Start

1. Click **"Use this template"** on GitHub
2. Clone your new repository
3. Update the package name:
   - Replace `com.example.template` with your package name
   - Update `applicationId` in `app/build.gradle.kts`
   - Rename directories under `app/src/main/java/`
4. Update app name in `app/src/main/res/values/strings.xml`
5. Build: `./gradlew assembleDebug`

## Building

| Command | Description |
|---------|-------------|
| `./gradlew assembleDebug` | Build debug APK |
| `./gradlew assembleRelease` | Build release APK |
| `./gradlew test` | Run unit tests |
| `./gradlew lint` | Run Android Lint |
| `./gradlew detekt` | Run Detekt static analysis |
| `./gradlew recordRoborazziDebug` | Record screenshot baselines |
| `./gradlew verifyRoborazziDebug` | Verify screenshots |
| `./gradlew connectedAndroidTest` | Run instrumented tests |

## Architecture

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/example/template/
│   │   │   ├── MainActivity.kt
│   │   │   └── ui/theme/
│   │   └── res/
│   ├── test/           # Unit tests + Roborazzi
│   └── androidTest/    # Instrumented tests
├── build.gradle.kts
└── proguard-rules.pro
```

## Stack

| Component | Version | Notes |
|-----------|---------|-------|
| Kotlin | 2.1.0 | Compose compiler aligned |
| Compose | 1.11.0-alpha02 | Alpha - cutting edge |
| Material3 | 1.5.0-alpha11 | Alpha - cutting edge |
| Navigation 3 | 1.0.0 | Stable |
| Detekt | 2.0.0-alpha.1 | With compose-rules 0.5.3 |
| Roborazzi | 1.55.0 | Screenshot testing |
| AGP | 8.13.2 | Android Gradle Plugin |

## CI/CD

- **Pull Requests**: Build, test, lint, detekt, screenshot verification
- **Main branch**: Full suite including instrumented tests
- **Tags (v*)**: Release build with GitHub Release creation

## Customization Checklist

- [ ] Update package name (`com.example.template`)
- [ ] Update `applicationId` in `app/build.gradle.kts`
- [ ] Update app name in `strings.xml`
- [ ] Replace app icons in `app/src/main/res/mipmap-*/`
- [ ] Update `CLAUDE.md` owner information
- [ ] Configure release signing
- [ ] Record screenshot baselines after UI changes

## License

MIT License - see [LICENSE](LICENSE)
