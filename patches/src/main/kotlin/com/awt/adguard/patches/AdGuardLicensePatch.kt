
package com.awt.adguard.patches

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.patch
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction35c
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import com.awt.adguard.patches.Constants.COMPATIBILITY_ADGUARD
import com.awt.adguard.patches.Constants.TARGET_CLASS

@Suppress("unused")
val adGuardLicenseSpoofPatch = patch(
    name = "Spoof Premium License",
    description = "Injects a fake paid license, redirects license checks to it, and nops anti-tamper logs.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_ADGUARD)

    execute {
        // 1. Inject the getPaidLicense() method into K0/b
        val targetClass = context.classes.first { it.type == TARGET_CLASS }
        
        val paidLicenseSmali = """
            .method public static getPaidLicense()LN0/i;
                .registers 7
                new-instance v0, LN0/i${'$'}n;
                const-string v1, ""
                sget-object v2, LN0/i${'$'}m;->Family:LN0/i${'$'}m;
                sget-object v3, LN0/i${'$'}l${'$'}a;->e:LN0/i${'$'}l${'$'}a;
                const/4 v4, 0x1
                const/16 v5, 0x9
                const-string v6, ""
                invoke-direct/range {v0 .. v6}, LN0/i${'$'}n;-><init>(Ljava/lang/String;LN0/i${'$'}m;LN0/i${'$'}l;IILjava/lang/String;)V
                return-object v0
            .end method
        """.trimIndent()

        // Add the method to the class
        targetClass.addMethod(paidLicenseSmali)

        // 2. Patch the target methods
        val returnLicenseSmali = """
            invoke-static {}, LK0/b;->getPaidLicense()LN0/i;
            move-result-object v0
            return-object v0
        """.trimIndent()

        // xb() -> redirect p1
        XbMethodFingerprint.method.addInstructions(0, """
            invoke-static {}, LK0/b;->getPaidLicense()LN0/i;
            move-result-object p1
        """.trimIndent())

        // l7() -> force return paid license
        L7MethodFingerprint.method.addInstructions(0, returnLicenseSmali)

        // T9() -> force return paid license
        T9MethodFingerprint.method.addInstructions(0, returnLicenseSmali)

        // O2() -> force empty void return
        O2MethodFingerprint.method.addInstructions(0, "return-void")

        // N6() -> force return paid license
        N6MethodFingerprint.method.addInstructions(0, returnLicenseSmali)

        // 3. Nop the anti-tamper Log calls
        nopLogCalls(LogDebugFingerprint.method)
        nopLogCalls(LogWarn1Fingerprint.method)
        nopLogCalls(LogInfoFingerprint.method)
    }
}

private fun nopLogCalls(method: com.android.tools.smali.dexlib2.iface.Method) {
    val impl = method.implementation ?: return
    for (i in impl.instructions.indices.reversed()) {
        val insn = impl.instructions[i]
        if (insn.opcode == Opcode.INVOKE_STATIC) {
            val ref = (insn as BuilderInstruction35c).reference as? MethodReference
            if (ref?.definingClass == "Landroid/util/Log;") {
                method.replaceInstruction(i, "nop")
            }
        }
    }
}