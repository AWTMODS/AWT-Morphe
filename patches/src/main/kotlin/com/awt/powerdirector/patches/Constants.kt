package com.awt.powerdirector.patches

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_POWERDIRECTOR =
        Compatibility(
            name = "PowerDirector",
            packageName = "com.cyberlink.powerdirector.DRA140225_01",
            apkFileType = ApkFileType.APKS, // PowerDirector is usually split (APKS)
            appIconColor = 0x1A73E8, // CyberLink Blue
            targets = listOf(
                AppTarget(version = "16.8.2"),
            ),
        )

    // The obfuscated class containing the premium check
    // Based on your snippet: .method public final v()Z in Ljh8;
    const val PREMIUM_CHECK_CLASS = "Ljh8;"
}
