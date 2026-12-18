package com.awt.brainpal.patches

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_BRAINPAL =
        Compatibility(
            name = "BrainPal",
            packageName = "com.brainrot.android",
            apkFileType = ApkFileType.APK,
            appIconColor = 0xE0544A,
            targets =
                listOf(
                    AppTarget(version = "27.0.731"),
                    AppTarget(version = "25.0.714"),
                    AppTarget(version = "25.0.713"),
                ),
        )

    // Not obfuscated: R8 kept the subscription model, both the package and the members.
    const val SUBSCRIPTION_STATE_CLASS =
        "Lcom/brainrot/android/feature_subscription/domain/model/SubscriptionState;"

    // PairIP (Google Play licensing wrapper) installed by the Play build.
    const val LICENSE_CLIENT_CLASS = "Lcom/pairip/licensecheck/LicenseClient;"

    // The reel-lock engine keeps its own copy of the Pro flag in three models, but they are
    // obfuscated (Laf/x;, Laf/n0;, Lye/d; in 25.0.714) and the flag lives in a public field
    // that consumers read directly, so there is no getter to patch. Their value is assigned
    // from SubscriptionState.isPlusUser(), which is why patching that getter is enough.
    const val LOCK_ENGINE_NOTE =
        "ReelsLockRulesState = Laf/x;, ReelsLockSheetState = Laf/n0;, D1LocksState = Lye/d; (25.0.714)"
}