package com.awt.adguard.patches

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_ADGUARD =
        Compatibility(
            name = "AdGuard VPN",
            packageName = "com.adguard.android",
            apkFileType = ApkFileType.APK,
            appIconColor = 0x67C15E, // AdGuard Green
            targets = listOf(AppTarget(version = "4.16.1")),
        )

    const val TARGET_CLASS = "LK0/b;"
}
