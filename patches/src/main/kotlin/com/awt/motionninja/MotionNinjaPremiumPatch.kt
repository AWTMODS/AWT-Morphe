package com.awt.motionninja.patches

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import com.awt.motionninja.patches.Constants.COMPATIBILITY_MOTION_NINJA

@Suppress("unused")
val motionNinjaPremiumUnlockPatch = patch(
    name = "Unlock Premium",
    description = "Forces isPro(), isProAvailable(), and the main license check to return true.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_MOTION_NINJA)

    execute {
        // 1. Force TransitionConfig.isPro() -> true
        val isProMethod = IsProFingerprint.methodOrNull
            ?: error("Could not find isPro() method.")
        
        isProMethod.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """.trimIndent()
        )

        // 2. Force TransitionConfig.isProAvailable() -> true
        val isProAvailableMethod = IsProAvailableFingerprint.methodOrNull
            ?: error("Could not find isProAvailable() method.")

        isProAvailableMethod.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """.trimIndent()
        )

        // 3. Force lac/o;->p(String) -> true (main license check)
        val licenseCheckMethod = LicenseCheckFingerprint.methodOrNull
            ?: error("Could not find lac/o;->p(Ljava/lang/String;)Z method.")

        licenseCheckMethod.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """.trimIndent()
        )
    }
}