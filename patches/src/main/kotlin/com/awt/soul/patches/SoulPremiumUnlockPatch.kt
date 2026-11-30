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

        // Find the exact instruction that assigns 0x0 using const/4
        // We drop the strict register check because Morphe might have remapped `p3` to `v3`, `v9`, etc.
        val targetIndex = method.instructions.indexOfFirst { insn ->
            insn.opcode == Opcode.CONST_4 &&
                (insn as BuilderInstruction11n).narrowLiteral == 0
        }

        if (targetIndex == -1) {
            error("Could not find any 'const/4 ..., 0x0' instruction in PayHelper constructor.")
        }

        // Get the instruction to preserve the exact register it writes to
        val targetInsn = method.instructions[targetIndex] as BuilderInstruction11n
        val targetRegister = targetInsn.registerA

        // Replace it with const/4 <same_register>, 0x2
        method.replaceInstruction(
            targetIndex,
            "const/4 v$targetRegister, 0x2" 
            // OR: BuilderInstruction11n(Opcode.CONST_4, targetRegister, 2)
        )
    }
}