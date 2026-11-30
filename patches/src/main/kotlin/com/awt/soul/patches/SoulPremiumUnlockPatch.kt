package com.awt.soul.patches

import app.morphe.patcher.extensions.InstructionExtensions.instructions
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.patch
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction11n
import com.awt.soul.patches.Constants.COMPATIBILITY_SOUL

@Suppress("unused")
val soulPremiumUnlockPatch = patch(
    name = "Unlock Premium",
    description = "Forces the PayHelper initialization to state 2 (Premium/Unlocked).",
    default = true,
) {
    compatibleWith(COMPATIBILITY_SOUL)

    execute {
        val method = PayHelperConstructorFingerprint.methodOrNull
            ?: error("PayHelper constructor not found. Verify class path and signature.")

        // Find the exact instruction: const/4 p3, 0x0
        val targetIndex = method.instructions.indexOfFirst { insn ->
            insn.opcode == Opcode.CONST_4 &&
                (insn as BuilderInstruction11n).registerA == 3 && // p3
                (insn as BuilderInstruction11n).narrowLiteral == 0
        }

        if (targetIndex == -1) {
            error("Could not find 'const/4 p3, 0x0' in PayHelper constructor.")
        }

        // Swap the value to 0x2 (Premium/Unlocked)
        method.replaceInstruction(
            targetIndex,
            "const/4 p3, 0x2"
        )
    }
}