# Contributing to LunaTunes

Thank you for your interest in contributing to **LunaTunes**! Every bug report, UI suggestion, translation, theme, and pull request helps make LunaTunes faster, cleaner, and better for everyone.

> Ways to support the project:
> - Star [`d4rxh/Luna-Tunes`](https://github.com/d4rxh/Luna-Tunes) on GitHub
> - Report bugs or share UI/UX ideas in Issues
> - Create and share Sky-Blue/dark theme packages or translations

---

## Table of Contents

- [Code of Conduct](#code-of-conduct)
- [Asking Questions & Reporting Bugs](#asking-questions--reporting-bugs)
- [Suggesting Enhancements](#suggesting-enhancements)
- [Setting Up Local Development](#setting-up-local-development)
- [Submitting Translations](#submitting-translations)

---

## Code of Conduct

Participation in this repository is governed by the [LunaTunes Code of Conduct](CODE_OF_CONDUCT.md). Please keep all discussions constructive and respectful.

---

## Asking Questions & Reporting Bugs

Before opening a new issue:

1. Verify you are running the [latest release](https://github.com/d4rxh/Luna-Tunes/releases/latest) of LunaTunes.
2. Search [existing issues](https://github.com/d4rxh/Luna-Tunes/issues) to avoid duplicates.
3. Include clear reproduction details:
   - App version (`Settings → About`) and OS / device model
   - Active built-in theme and active metadata/audio plugins
   - Steps to reproduce, expected behavior, and actual behavior (screenshots/logs help)

> **Security note:** Do not post private credentials, tokens, or sensitive cookies in public issue threads.

---

## Suggesting Enhancements

Open an issue at [`github.com/d4rxh/Luna-Tunes/issues/new`](https://github.com/d4rxh/Luna-Tunes/issues/new) describing:
- The problem or workflow gap you want solved
- Proposed design or mockups (if UI-related)
- Why it benefits LunaTunes users cleanly without adding bloat

---

## Setting Up Local Development

LunaTunes is built with **Kotlin Compose Multiplatform**, **Material/Millennium theming**, and **Rust** (`uniffi` + `gobley`).

### Prerequisites
- **JDK 21** (Temurin recommended)
- **Rust 1.99.1** (`rustup` + `cargo`)
- **Android SDK** (for Android builds)
- **Local `ComposeNativeWebview` dependency**:
  ```bash
  git clone https://github.com/KRTirtho/ComposeNativeWebview.git
  cd ComposeNativeWebview
  git checkout b11ac748de1219f9432338c067a2c5dafef3072a
  ./gradlew :webview-compose:publishToMavenLocal
  ```

### Build & Test Commands
```bash
# Run validation & unit tests
./gradlew :composeApp:jvmTest \
  --tests "*BuiltInThemesTest*" \
  --tests "*ThemeSelectionTest*" \
  --tests "*StringsXmlEscapesTest*" \
  --tests "*ThemeRuntimeTest*" \
  --tests "*PluginBrandingTest*"

# Assemble debug Android APK
./gradlew :composeApp:assembleStableDebug
```

When submitting a Pull Request:
- Keep changes scoped and follow existing Compose Multiplatform / theming slot conventions.
- Run relevant unit tests before pushing and describe your changes clearly.
- By contributing, you agree that your contributions are licensed under **AGPL-3.0** (`LICENSE`).

---

## Submitting Translations

1. Strings live in Compose Multiplatform resources under `composeApp/src/commonMain/composeResources/values/strings.xml` (and locale folders like `values-hi/strings.xml`, `values-es/strings.xml`, etc.).
2. Preserve format placeholders such as `%1$s` and escape apostrophes properly (`\'` or typographic `’`).
3. Validate with `./gradlew :composeApp:jvmTest --tests "*StringsXmlEscapesTest*"` before opening a Pull Request.
