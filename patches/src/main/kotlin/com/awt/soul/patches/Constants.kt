package com.awt.soul.patches

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_SOUL =
        Compatibility(
            name = "Soul Browser",
            packageName = "com.mycompany.app.soulbrowser",
            apkFileType = ApkFileType.APK,
            appIconColor = 0xFF5722,
            targets = listOf(
                AppTarget(version = "1.4.86"),
            ),
        )

    const val PAY_HELPER_CLASS = "Lcom/mycompany/app/help/PayHelper;"
}
