package com.awt.adguard.patches

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.MethodReference

internal object XbMethodFingerprint : Fingerprint(
    definingClass = Constants.TARGET_CLASS,
    name = "xb",
    returnType = "V",
    parameters = listOf("LN0/i;")
)

internal object L7MethodFingerprint : Fingerprint(
    definingClass = Constants.TARGET_CLASS,
    name = "l7",
    returnType = "LN0/i;",
    parameters = listOf("LK0/a\$a;", "LK0/a\$e;")
)

internal object T9MethodFingerprint : Fingerprint(
    definingClass = Constants.TARGET_CLASS,
    name = "T9",
    returnType = "LN0/i;",
    parameters = listOf("Z", "LK0/a\$e;")
)

internal object O2MethodFingerprint : Fingerprint(
    definingClass = Constants.TARGET_CLASS,
    name = "O2",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;")
)

internal object N6MethodFingerprint : Fingerprint(
    definingClass = Constants.TARGET_CLASS,
    name = "N6",
    returnType = "LN0/i;",
    parameters = emptyList()
)

// Helper for Log removal matching
private fun isLogCall(insn: com.android.tools.smali.dexlib2.iface.instruction.Instruction, methodName: String): Boolean {
    if (insn.opcode != Opcode.INVOKE_STATIC) return false
    val ref = (insn as? ReferenceInstruction)?.reference as? MethodReference ?: return false
    return ref.definingClass == "Landroid/util/Log;" && ref.name == methodName
}

internal object LogDebugFingerprint : Fingerprint(
    custom = { method, _ -> method.implementation?.instructions?.any { isLogCall(it, "d") } == true }
)

internal object LogWarn1Fingerprint : Fingerprint(
    custom = { method, _ -> method.implementation?.instructions?.any { isLogCall(it, "w") } == true }
)

internal object LogInfoFingerprint : Fingerprint(
    custom = { method, _ -> method.implementation?.instructions?.any { isLogCall(it, "i") } == true }
)