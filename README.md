<div align="center">
  <img width="860" src="assets/branding/luna-tunes-banner.png" alt="LunaTunes Banner">

  <br/>

  **A sleek Pitch-Black & Sky-Blue open-source music streaming client.**
  <br/>
  Built with Kotlin Compose Multiplatform &amp; Rust, customized from [Spotube](https://github.com/team-spotube/spotube).

  <br/>

  [![Android Release APK](https://github.com/d4rxh/Luna-Tunes/actions/workflows/lunatunes-android.yml/badge.svg)](https://github.com/d4rxh/Luna-Tunes/actions/workflows/lunatunes-android.yml)
  [![Latest Release](https://img.shields.io/github/v/release/d4rxh/Luna-Tunes?color=38BDF8&label=Release)](https://github.com/d4rxh/Luna-Tunes/releases/latest)
  [![License: AGPL-3.0](https://img.shields.io/badge/License-AGPL--3.0-0EA5E9.svg)](LICENSE)

</div>

---

## ✨ What's New in LunaTunes

- 🌑 **Luna Midnight Theme (Default):** Pitch-black OLED obsidian surfaces (`#030508` / `#070C14`) paired with glowing sky-blue accents (`#38BDF8`) and customizable sky-accent presets (*Sky Blue*, *Moon Ice*, *Electric Azure*, *Deep Cobalt*) right inside **Settings → Appearance → Themes**.
- 💿 **Custom Jewel Moon-Disc Identity:** Custom launcher icons, adaptive Android icons, Material You monochrome moon-star emblem, status bar playback icon, and in-app **LunaTunes** wordmark.
- 🎵 **Built-in Streaming & Synced Lyrics:** Powered by modular plugin architecture with built-in **NewPipe YouTube** audio streaming and **LRCLIB** real-time karaoke lyrics.
- ⬇️ **Offline Downloads & Local Library:** Download tracks with metadata tags or browse local music folders directly from your phone or desktop.
- 🤝 **Group Jam & LAN Remote:** Listen together in synced rooms or control playback across devices on your local network.
- 🔒 **Ad-Free & Open Source:** Zero ads, zero tracking, zero subscriptions — libre software licensed under `AGPL-3.0`.

---

## 📲 Download Android APK

Grab the latest compiled universal APK (`com.d4rxh.lunatunes`) from GitHub:

- 👉 **[Download Latest APK from GitHub Releases](https://github.com/d4rxh/Luna-Tunes/releases/latest)**
- ⚙️ Or download build artifacts directly from **[GitHub Actions](https://github.com/d4rxh/Luna-Tunes/actions/workflows/lunatunes-android.yml)**

---

## 🎨 Theme & Customization

LunaTunes ships with **Luna Midnight (`builtin:luna`)** enabled by default in Dark mode. You can customize its parameters live from **Settings → Look & Feel → Themes**:

| Parameter | Options / Range | Default |
|---|---|---|
| **Sky Accent** | `Sky Blue (#38BDF8)`, `Moon Ice (#7DD3FC)`, `Electric Azure (#0EA5E9)`, `Deep Cobalt (#3B82F6)` | `Sky Blue` |
| **Corner Radius** | `4` – `20` dp | `12` |
| **Density** | `Compact`, `Comfortable`, `Spacious` | `Comfortable` |

---

## 🛠️ Building from Source

### Prerequisites
- **JDK 21** (Temurin recommended)
- **Rust 1.99.1** (`rustup` + `cargo`, pinned for Gobley 0.3.7 compatibility)
- **Android SDK** (for Android APKs)
- **ComposeNativeWebview** published to `~/.m2/repository`:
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
*(Or `:composeApp:assembleStableDebug` for unsigned/debug local testing.)*

### Run Theme & String Tests
```bash
./gradlew :composeApp:jvmTest --tests "*BuiltInThemesTest*" --tests "*ThemeSelectionTest*" --tests "*StringsXmlEscapesTest*" --tests "*ThemeRuntimeTest*"
```

---

## 📜 License & Attribution

**LunaTunes** is free software licensed under the **GNU Affero General Public License v3.0 ([LICENSE](LICENSE))**.  
Upstream project credit: [Spotube](https://github.com/team-spotube/spotube) by Kingkor Roy Tirtho and Spotube Contributors.
