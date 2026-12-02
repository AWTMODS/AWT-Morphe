package com.awt.adguard.patches

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.patch
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.MutableMethodImplementation
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction35c
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import com.awt.adguard.patches.Constants.COMPATIBILITY_ADGUARD
// IMPORTANT: Import MutableMethod from Morphe
// ❌ Old path (may not exist in your version)
// import app.morphe.patcher.extensions.MutableMethod

// ✅ Correct path
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
@Suppress("unused")
val adGuardLicenseSpoofPatch = patch(
    name = "Spoof Premium License",
    description = "Forces AdGuard to use a fake paid license and nops anti-tamper logs.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_ADGUARD)

    execute {
        // Reusable Smali to create the Paid License object
        val createLicenseSmali = """
            new-instance v0, LN0/i${'$'}n;
            const-string v1, ""
            sget-object v2, LN0/i${'$'}m;->Family:LN0/i${'$'}m;
            sget-object v3, LN0/i${'$'}l${'$'}a;->e:LN0/i${'$'}l${'$'}a;
            const/4 v4, 0x1
            const/16 v5, 0x9
            const-string v6, ""
            invoke-direct/range {v0 .. v6}, LN0/i${'$'}n;-><init>(Ljava/lang/String;LN0/i${'$'}m;LN0/i${'$'}l;IILjava/lang/String;)V
        """.trimIndent()

        // 1. Redirect xb() to use the fake license
        XbMethodFingerprint.method.addInstructions(0, "$createLicenseSmali\n    move-object p1, v0")

        // 2. Force return fake license for l7(), T9(), N6()
        val returnLicenseSmali = "$createLicenseSmali\n    return-object v0"
        
        L7MethodFingerprint.method.addInstructions(0, returnLicenseSmali)
        T9MethodFingerprint.method.addInstructions(0, returnLicenseSmali)
        N6MethodFingerprint.method.addInstructions(0, returnLicenseSmali)

        // 3. Force empty void return for O2()
        O2MethodFingerprint.method.addInstructions(0, "return-void")

        // 4. Nop the anti-tamper Log calls
        nopLogCalls(LogDebugFingerprint.method)
        nopLogCalls(LogWarn1Fingerprint.method)
        nopLogCalls(LogInfoFingerprint.method)
    }
}

// FIX: Change parameter type to Morphe's MutableMethod
private fun nopLogCalls(method: app.morphe.patcher.util.proxy.mutableTypes.MutableMethod) {
    val impl = method.implementation ?: return
    for (i in impl.instructions.indices.reversed()) {
        val insn = impl.instructions[i]
        if (insn.opcode == Opcode.INVOKE_STATIC) {
            val ref = (insn as? BuilderInstruction35c)?.reference as? MethodReference
            if (ref?.definingClass == "Landroid/util/Log;") {
                // Now this works because method is MutableMethod
                method.replaceInstruction(i, "nop")
            }
        }
    }
}