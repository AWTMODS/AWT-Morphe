package com.awt.brainpal.patches

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import com.awt.brainpal.patches.Constants.COMPATIBILITY_BRAINPAL

/**
 * BrainPal's Play build is wrapped with PairIP. Before any app code runs,
 * [com.pairip.application.Application.attachBaseContext] calls
 * [com.pairip.licensecheck.LicenseClient.checkLicense], which binds to Play's licensing service.
 * On a device without a Play-issued license the service fails, PairIP starts LicenseActivity and
 * the user gets the "Get this app from Play" wall - independent of the Pro subscription state.
 *
 * Three patches, all inside PairIP:
 *  - checkLicense -> no-op, the service is never contacted
 *  - isLocalCheckPassed -> true
 *  - performLocalInstallerCheck -> true
 */
@Suppress("unused")
val playLicenseBypassPatch = patch(
    name = "Bypass Play license check",
    description = "Neutralises the PairIP license check that shows the \"Get this app from Play\" " +
        "dialog on installs that did not come from the Play Store.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_BRAINPAL)

    execute {
        CheckLicenseFingerprint.method.addInstructions(0, "return-void")

        IsLocalCheckPassedFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """.trimIndent(),
        )

        PerformLocalInstallerCheckFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """.trimIndent(),
        )
    }
}