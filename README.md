<div align="center">
  <img width="860" src="assets/branding/luna-tunes-banner.png" alt="LunaTunes Banner">

  <br/>

  **A sleek Pitch-Black & Sky-Blue open-source music streaming client.**
  <br/>
  Kawai-inspired floating UI crafted with Kotlin Compose Multiplatform &amp; Rust.

  <br/>

  [![Android Release APK](https://github.com/d4rxh/Luna-Tunes/actions/workflows/lunatunes-android.yml/badge.svg)](https://github.com/d4rxh/Luna-Tunes/actions/workflows/lunatunes-android.yml)
  [![Latest Release](https://img.shields.io/github/v/release/d4rxh/Luna-Tunes?color=38BDF8&label=Release)](https://github.com/d4rxh/Luna-Tunes/releases/latest)
  [![License: AGPL-3.0](https://img.shields.io/badge/License-AGPL--3.0-0EA5E9.svg)](LICENSE)

</div>

---

## 📖 About LunaTunes

**LunaTunes** is an ad-free, open-source cross-platform music streaming player (`com.d4rxh.lunatunes`) designed around a high-contrast **OLED Pitch-Black (`#000000`) & Electric Sky-Blue (`#38BDF8`)** aesthetic. Inspired by the clean floating layout of [Kawai](https://github.com/d4rxh/Kawai) and powered by the modular Kotlin Multiplatform + Rust core of Spotube, LunaTunes delivers fast native playback without ads, subscriptions, or telemetry.

---

## ✨ Key Features & UI Highlights

- **Floating Pill Navigation & Mini-Player:** Centered dark capsule navigation bar where only the active tab expands into a glowing Sky-Blue pill, paired with a rounded floating mini-player and bottom progress strip.
- **Kawai-Style Expanded Player:** Top atmospheric Sky-Blue glow, `20dp` rounded cover art, left-aligned bold track title & clickable artists next to the Heart toggle, centered `64dp` Sky-Blue circular Play/Pause FAB, and one-tap **Queue / Lyrics / Alternative Source** action pills.
- **Home `"Jump back in"` Grid & Cards:** 2-column compact shortcut tiles for instant replay alongside crisp filter pills and borderless media cards with circular Sky-Blue Play buttons.
- **3 Built-in Pitch-Black & Sky-Blue Themes:** Switch live between **Luna Spotify Black** (`builtin:luna`, Default), **Luna Deep Sky** (`builtin:luna-abyss`), and **Luna Moon Ice** (`builtin:luna-frost`) under **Settings → Appearance → Themes**.
- **Built-In Streaming & Synced Lyrics:** Modular plugin engine with **NewPipe YouTube** audio streaming, **LRCLIB** real-time karaoke lyrics, and clean LunaTunes plugin manager branding.
- **Offline Downloads & Local Library:** Save tracks locally with metadata tags or scan local device audio folders.
- **Group Jam & LAN Remote:** Listen in sync with friends via Jam rooms or control playback across devices on the same Wi-Fi network.
- **In-App About & Updates:** Built-in About section in Settings with live version/build details, release notes, source repository links, privacy policy, and open-source licensing.

---

## 📲 Download Android APK

Get the latest signed universal Android APK directly from GitHub:

- 👉 **[Download Latest APK (GitHub Releases)](https://github.com/d4rxh/Luna-Tunes/releases/latest)**
- ⚙️ **[CI Builds & Artifacts (GitHub Actions)](https://github.com/d4rxh/Luna-Tunes/actions/workflows/lunatunes-android.yml)**

---

## 🎨 Themes & Live Customization

Customize **LunaTunes** live without restarting under **Settings → Appearance → Themes**:

| Built-in Theme | ID | Style |
|---|---|---|
| **Luna Spotify Black** *(Default)* | `builtin:luna` | Pure `#000000` OLED canvas + `#38BDF8` Sky Blue |
| **Luna Deep Sky** | `builtin:luna-abyss` | Deep abyssal obsidian (`#020307`) + Electric Azure (`#0EA5E9`) |
| **Luna Moon Ice** | `builtin:luna-frost` | Dark midnight slate (`#05070B`) + Moonlight Ice (`#7DD3FC`) |

### Adjustable Parameters

| Parameter | Options / Range | Default |
|---|---|---|
| **Sky Accent** | `Sky Blue (#38BDF8)`, `Moon Ice (#7DD3FC)`, `Electric Azure (#0EA5E9)`, `Deep Cobalt (#3B82F6)` | `Sky Blue` |
| **Corner Radius** | `4` – `20` dp | `12` |
| **Density** | `Compact`, `Comfortable`, `Spacious` | `Comfortable` |

---

## 🛠️ Building from Source

### Prerequisites
- **JDK 21** (Eclipse Temurin recommended)
- **Rust 1.99.1** (`rustup` + `cargo`, pinned for Gobley 0.3.7 compatibility)
- **Android SDK** (for building Android APKs)
- **ComposeNativeWebview** published to local Maven (`~/.m2/repository`):
  ```bash
  git clone https://github.com/KRTirtho/ComposeNativeWebview.git
  cd ComposeNativeWebview
  git checkout b11ac748de1219f9432338c067a2c5dafef3072a
  ./gradlew :webview-compose:publishToMavenLocal
  ```

### Build Android APK
```bash
./gradlew :composeApp:assembleStableRelease
```
*(Or `./gradlew :composeApp:assembleStableDebug` for local unsigned testing.)*

### Run Validation & Unit Tests
```bash
./gradlew :composeApp:jvmTest \
  --tests "*BuiltInThemesTest*" \
  --tests "*ThemeSelectionTest*" \
  --tests "*StringsXmlEscapesTest*" \
  --tests "*ThemeRuntimeTest*" \
  --tests "*PluginBrandingTest*"
```

---

## 📚 Project Documentation

- **[Privacy Policy](PRIVACY_POLICY.md)** — Local-first data handling and external plugin transparency
- **[Contributing Guide](CONTRIBUTION.md)** — How to report bugs, suggest UI improvements, and submit pull requests
- **[Code of Conduct](CODE_OF_CONDUCT.md)** — Community expectations and collaboration guidelines
- **[License (AGPL-3.0)](LICENSE)** — Full copyleft license terms

---

## 📜 License & Attribution

**LunaTunes** is free, libre software licensed under the **GNU Affero General Public License v3.0 ([LICENSE](LICENSE))**.  
UI layout inspired by **[Kawai](https://github.com/d4rxh/Kawai)**. Upstream Kotlin Multiplatform + Rust core originally created by **[Spotube](https://github.com/team-spotube/spotube)** (Kingkor Roy Tirtho and Spotube Contributors).
