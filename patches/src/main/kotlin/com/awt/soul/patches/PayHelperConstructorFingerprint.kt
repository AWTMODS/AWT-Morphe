package com.awt.soul.patches

import app.morphe.patcher.Fingerprint

/**
 * Targets the PayHelper constructor:
 *
 *   .method public constructor <init>(Landroid/content/Context;ZLcom/mycompany/app/help/PayHelper$PayListener;)V
 *       .registers 12
 */
internal object PayHelperConstructorFingerprint : Fingerprint(
    definingClass = Constants.PAY_HELPER_CLASS,
    name = "<init>",
    returnType = "V",
    parameters = listOf(
        "Landroid/content/Context;",
        "Z",
        "Lcom/mycompany/app/help/PayHelper$PayListener;",
    ),
)