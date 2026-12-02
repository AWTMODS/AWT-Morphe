
package com.awt.adguard.patches

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.filters.methodCall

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

// Fingerprints for the Log removals
internal object LogDebugFingerprint : Fingerprint(
    filters = listOf(
        methodCall(smali = "Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I")
    )
)

internal object LogWarn1Fingerprint : Fingerprint(
    filters = listOf(
        methodCall(smali = "Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/Throwable;)I")
    )
)

internal object LogInfoFingerprint : Fingerprint(
    filters = listOf(
        methodCall(smali = "Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I")
    )
)