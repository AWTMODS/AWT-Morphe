
package com.awt.powerdirector.patches

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import com.awt.powerdirector.patches.Constants.COMPATIBILITY_POWERDIRECTOR

@Suppress("unused")
val powerDirectorPremiumPatch = patch(
    name = "Unlock Premium",
    description = "Forces the premium check (v) to return true.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_POWERDIRECTOR)

    execute {
        val method = PremiumCheckFingerprint.methodOrNull
            ?: error("Could not find the premium check method.")

        // Inject the forced return at the very start of the method
        method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """.trimIndent()
        )
    }
}