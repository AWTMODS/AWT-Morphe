package com.awt.brainpal.patches

import app.morphe.patcher.Fingerprint

/**
 * Targets [com.brainrot.android.feature_subscription.domain.model.SubscriptionState.isPlusUser].
 *
 * Original method:
 *   .method public final isPlusUser()Z
 *       .registers 2
 *       iget-boolean v0, p0, Lcom/brainrot/android/feature_subscription/domain/model/SubscriptionState;->isPlusUser:Z
 *       return v0
 *   .end method
 *
 * This is the single choke point for the whole app: it is called from 34 places across the
 * subscription, reel-lock and settings screens, and the lock engine copies the value into its
 * own state models. Patching here covers every Pro gate at once.
 */
internal object IsPlusUserFingerprint : Fingerprint(
    definingClass = Constants.SUBSCRIPTION_STATE_CLASS,
    name = "isPlusUser",
    returnType = "Z",
    parameters = emptyList(),
)

/**
 * Targets PairIP's license entry point:
 *
 *   .method public static checkLicense(Landroid/content/Context;)V
 *
 * Called from [com.pairip.application.Application.attachBaseContext] (before any app code runs)
 * and from [com.pairip.licensecheck.LicenseContentProvider]. When Play licensing cannot verify
 * the install source it starts LicenseActivity, which is the "Get this app from Play" wall.
 * Both call sites go through this method.
 */
internal object CheckLicenseFingerprint : Fingerprint(
    definingClass = Constants.LICENSE_CLIENT_CLASS,
    name = "checkLicense",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;"),
    isStatic = true,
)

/**
 * Targets the PairIP local install-source check:
 *
 *   .method private static isLocalCheckPassed()Z
 */
internal object IsLocalCheckPassedFingerprint : Fingerprint(
    definingClass = Constants.LICENSE_CLIENT_CLASS,
    name = "isLocalCheckPassed",
    returnType = "Z",
    parameters = emptyList(),
    isStatic = true,
)

/**
 * Targets the PairIP installer check that reads PackageManager#getInstallerPackageName:
 *
 *   .method private performLocalInstallerCheck()Z
 */
internal object PerformLocalInstallerCheckFingerprint : Fingerprint(
    definingClass = Constants.LICENSE_CLIENT_CLASS,
    name = "performLocalInstallerCheck",
    returnType = "Z",
    parameters = emptyList(),
)