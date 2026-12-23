package com.awt.mimo.patches

import app.morphe.patcher.patch.patch
import app.morphe.patches.all.misc.fix.spoofsignature.spoofSignaturePatch
import com.awt.mimo.patches.Constants.COMPATIBILITY_MIMO

@Suppress("unused")
val mimoSignatureSpoofPatch = patch(
    name = "Signature spoof",
    description = "Spoofs the original release signing certificate to bypass Mimo's license/signature checks.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_MIMO)

    dependsOn(spoofSignaturePatch)
}
