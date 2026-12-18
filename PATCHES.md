# Patches

> Generated from `patches-list.json` — **v1.3.0-dev.9** (`dev`) · **18 patches** across **8 apps** · back to [README](README.md)

---

## AdGuard VPN (com.adguard.android)

**Supported versions:** `4.16.1`

| Patch | Details |
|---|---|
| **Spoof Premium License** | Forces AdGuard to use a fake paid license and nops anti-tamper logs. |

---

## BrainPal (com.brainrot.android)

**Supported versions:** `27.0.731` `25.0.714` `25.0.713`

| Patch | Details |
|---|---|
| **Bypass Play license check** | Neutralises the PairIP license check that shows the "Get this app from Play" dialog on installs that did not come from the Play Store. |
| **Unlock Pro** | Forces SubscriptionState.isPlusUser() to return true, which unlocks every subscription gate in the app: the reel/shorts lock engine, the Pro-only settings and the paywall screens. All Pro logic reads this one value, so a single method patch covers the whole feature set. |

---

## Mimo (com.getmimo)

**Supported versions:** `9.39`

| Patch | Details |
|---|---|
| **Force premium subscription tier** | Overwrites the SubscriptionTier parameter with the premium enum constant in the Mimo IAP-model constructor. |
| **Signature spoof** | Redirects PackageManager.getPackageInfo(...) through the universal SignatureSpoof helper so the original release signing certificate is returned, bypassing license/signature checks. REQUIRES the universal 'Signature spoof' patch to be enabled as well. |

---

## Motion Ninja (com.accarunit.motionvideoeditor)

**Supported versions:** `4.1.8`

| Patch | Details |
|---|---|
| **Unlock Premium** | Forces isPro(), isProAvailable(), and the main license check to return true. |

---

## Obsidian (md.obsidian)

**Supported versions:** `1.15.1`

| Patch | Details |
|---|---|
| **Disable mobile feedback banner** | Hides the periodic mobile feedback banner that is shown above the editor. |
| **Unlock Catalyst tier** | Reports a Catalyst VIP tier for the local account state so the Catalyst settings entry, insider/early-access toggle and upgrade prompts behave as licensed. |
| **Unlock commercial license** | Skips the /subscription/business validation call and accepts any commercial license key entered in the account settings. |

---

## PowerDirector (com.cyberlink.powerdirector.DRA140225_01)

**Supported versions:** `16.8.2`

| Patch | Details |
|---|---|
| **Unlock Premium** | Forces the premium check (v) to return true. |

---

## Regain (ai.regainapp)

**Supported versions:** `79.3.2222` `77.1.2172` `76.3.2156` `76.2.2151` `76.1.2139`

| Patch | Details |
|---|---|
| **MicroG-RE support** | Routes Regain Google ID Credential Manager, supported GMS service actions, and Firebase C2DM names to MicroG-RE; configures Regain package/signature metadata. |
| **Pro user unlock** | Always returns true for isProUser() to enable Pro features during testing. |

---

## Soul Browser (com.mycompany.app.soulbrowser)

**Supported versions:** `1.4.86`

| Patch | Details |
|---|---|
| **Unlock Premium** | Forces the PayHelper initialization to state 2 (Premium/Unlocked). |

---

## Universal

| Patch | Details |
|---|---|
| **Change installer source** | Spoofs the installer source so the app appears to be installed from an app store.<br><sub>Options: Spoofed package installer name</sub> |
| **Clone app** | Changes the app package name to allow installing the same app multiple times. By default ".morphe" is appended to the package name. Each cloned install must use a unique package name. Cloning does not work with all apps and using this patch may cause app crashes or other unexpected behavior.<br><sub>Options: Package name, Update permissions, Update providers</sub> |
| **Disable Play Store updates** | Disables Play Store updates by setting the version code to the maximum allowed. This patch may cause unexpected issues with some apps and does not work if the app is installed by root mounting |
| **Override certificate pinning** | Overrides certificate pinning, allowing to inspect traffic via a proxy. |
| **Spoof signature** | Spoofs the package signature of the original APK. |
