# 🧩 AWT Morphe Patches

Official Morphe patch bundle by **AWTMODS** for Android apps and universal utilities.

## ❓ About

Patches for Android apps, distributed as a Morphe patch bundle. The Regain patch set includes an optional MicroG-RE integration for Google ID Credential Manager and supported GMS services.

See [Regain MicroG-RE integration notes](docs/GMSCORE_INTEGRATION.md) for provider setup, patch behavior, and the remaining device checks.

### How to use these patches

Click the button below, or manually add this repo url to Morphe Manager: https://github.com/AWTMODS/AWT-Morphe

<a href="https://morphe.software/add-source?github=AWTMODS/AWT-Morphe">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

### 💬 Telegram

Join our Telegram channel for updates: [t.me/awtpatches](https://t.me/awtpatches)

## 🩹 Patches list

<!-- PATCHES_START -->
> **[v1.3.0-dev.9](https://github.com/AWTMODS/AWT-Morphe/releases/tag/v1.3.0-dev.9)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`dev`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**18 patches** across **8 apps**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**AdGuard VPN**](PATCHES.md#adguard-vpn-comadguardandroid) | 1 | `4.16.1` | [`com.adguard.android`](https://play.google.com/store/apps/details?id=com.adguard.android) |
| 2 | [**BrainPal**](PATCHES.md#brainpal-combrainrotandroid) | 2 | `27.0.731`, `25.0.714`, `25.0.713` | [`com.brainrot.android`](https://play.google.com/store/apps/details?id=com.brainrot.android) |
| 3 | [**Mimo**](PATCHES.md#mimo-comgetmimo) | 2 | `9.39` | [`com.getmimo`](https://play.google.com/store/apps/details?id=com.getmimo) |
| 4 | [**Motion Ninja**](PATCHES.md#motion-ninja-comaccarunitmotionvideoeditor) | 1 | `4.1.8` | [`com.accarunit.motionvideoeditor`](https://play.google.com/store/apps/details?id=com.accarunit.motionvideoeditor) |
| 5 | [**Obsidian**](PATCHES.md#obsidian-mdobsidian) | 3 | `1.15.1` | [`md.obsidian`](https://play.google.com/store/apps/details?id=md.obsidian) |
| 6 | [**PowerDirector**](PATCHES.md#powerdirector-comcyberlinkpowerdirectordra140225_01) | 1 | `16.8.2` | [`com.cyberlink.powerdirector.DRA140225_01`](https://play.google.com/store/apps/details?id=com.cyberlink.powerdirector.DRA140225_01) |
| 7 | [**Regain**](PATCHES.md#regain-airegainapp) | 2 | `79.3.2222`, `77.1.2172`, `76.3.2156`, `76.2.2151`, `76.1.2139` | [`ai.regainapp`](https://play.google.com/store/apps/details?id=ai.regainapp) |
| 8 | [**Soul Browser**](PATCHES.md#soul-browser-commycompanyappsoulbrowser) | 1 | `1.4.86` | [`com.mycompany.app.soulbrowser`](https://play.google.com/store/apps/details?id=com.mycompany.app.soulbrowser) |
| 9 | [**Universal**](PATCHES.md#universal) | 5 | — | — |
<!-- PATCHES_END -->

### 🛠️ Building locally

- Run `./gradlew buildAndroid`
- The built patches .mpp file is found in `patches/build/libs/patches-*.mpp`
- Patch the mpp file using [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop)
  like any other patch bundle.

See the [Morphe documentation](https://github.com/MorpheApp/morphe-documentation) for more information.

## 📜 License

AWT Morphe Patches are licensed under the [GNU General Public License v3.0](LICENSE).
