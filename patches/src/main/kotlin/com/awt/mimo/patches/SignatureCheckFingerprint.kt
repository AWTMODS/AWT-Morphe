package com.awt.mimo.patches

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.filters.methodCall

/**
 * Targets any method containing a call to:
 *   Landroid/content/pm/PackageManager;->getPackageInfo(...)
 *
 * Uses instruction-level filtering so it works even when Mimo obfuscates
 * the caller's class/method name or strips string literals.
 */
internal object SignatureCheckFingerprint : Fingerprint(
    filters = listOf(
        methodCall(
            smali = "Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;"
        ),
    ),
)