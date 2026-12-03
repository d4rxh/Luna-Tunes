# Privacy Policy — LunaTunes

**Effective Date:** December 3, 2026

**LunaTunes** (`com.d4rxh.lunatunes`) is free, open-source music client software distributed under the GNU Affero General Public License v3.0 (`AGPL-3.0`) at [`github.com/d4rxh/Luna-Tunes`](https://github.com/d4rxh/Luna-Tunes).

---

## 1. No Telemetry, Ads, or Tracking

- LunaTunes does **not** include advertisements, analytics SDKs, crash trackers, or user profiling services.
- Your listening history, favorites, playlists, theme choices, and application preferences are stored **locally on your device**.

## 2. Credentials & Local Storage

- Account tokens or session cookies (when you sign into an optional plugin or scrobbling integration) are stored locally in your device's application storage and are never transmitted to any LunaTunes developer server.
- Downloaded tracks and local music folders are accessed only from directories you explicitly choose on your device.

## 3. Plugins & Third-Party Services

LunaTunes uses a modular plugin architecture (including built-in **NewPipe YouTube** audio streaming and **LRCLIB** lyrics lookup, plus any optional third-party `.smplug` plugins you choose to install):

- When you fetch metadata, stream audio, fetch lyrics, check GitHub for app/theme/plugin updates, or join a **Group Jam** room, network requests are sent directly from your device to those respective services.
- Each installed plugin declares the capabilities and cookie domains it requests before installation so you can review and approve them.
- Third-party websites, streaming providers, and GitHub repositories operate under their own respective privacy policies.

## 4. Network & Local Discovery

- Optional features such as **LAN Remote Control** and **Group Jam** use local network discovery (`mDNS`) or the configured Jam room server URL to sync playback only when you enable or start a session.

## 5. Logs

- Application logs remain strictly on your device and are never uploaded automatically.

## 6. Children’s Privacy

- LunaTunes does not knowingly collect personal information from children under 13. Because LunaTunes does not operate central user-data servers, no personal account records are stored by the maintainers.

## 7. Changes & Contact

- Updates to this Privacy Policy will be published in [`PRIVACY_POLICY.md`](https://github.com/d4rxh/Luna-Tunes/blob/main/PRIVACY_POLICY.md).
- For privacy questions or security reports, please open an issue at [`github.com/d4rxh/Luna-Tunes/issues`](https://github.com/d4rxh/Luna-Tunes/issues).
