package com.awt.motionninja.patches

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_MOTION_NINJA =
        Compatibility(
            name = "Motion Ninja",
            packageName = "com.accarunit.motionvideoeditor",
            apkFileType = ApkFileType.APK,
            appIconColor = 0xFF0000, // Red icon color
            targets = listOf(
                AppTarget(version = "4.1.8"),
            ),
        )

    const val TRANSITION_CONFIG_CLASS = "Lcom/lightcone/ae/config/transition/TransitionConfig;"
    const val AC_O_CLASS = "Lac/o;"
}
