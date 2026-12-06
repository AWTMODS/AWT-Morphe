package com.awt.obsidian.patches

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_OBSIDIAN =
        Compatibility(
            name = "Obsidian",
            packageName = "md.obsidian",
            apkFileType = ApkFileType.APK,
            appIconColor = 0x7C3AED,
            targets = listOf(AppTarget(version = "1.15.1")),
        )

    /**
     * Obsidian Android is a Capacitor shell around the desktop web app.
     * All account/license logic lives in this bundle, there is no equivalent in the DEX files.
     */
    const val APP_JS = "assets/public/app.js"

    /** localStorage key the account singleton (`be`) is persisted under. */
    const val ACCOUNT_STORAGE_KEY = "obsidian-account"

    /** Tier string the account model returns for Catalyst VIP accounts. */
    const val CATALYST_VIP_TIER = "vip"
}