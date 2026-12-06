package com.awt.brainpal.patches

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import com.awt.brainpal.patches.Constants.COMPATIBILITY_BRAINPAL

@Suppress("unused")
val proUnlockPatch = patch(
    name = "Unlock Pro",
    description = "Forces SubscriptionState.isPlusUser() to return true, which unlocks every " +
        "subscription gate in the app: the reel/shorts lock engine, the Pro-only settings and " +
        "the paywall screens. All Pro logic reads this one value, so a single method patch " +
        "covers the whole feature set.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_BRAINPAL)

    execute {
        IsPlusUserFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """.trimIndent(),
        )
    }
}