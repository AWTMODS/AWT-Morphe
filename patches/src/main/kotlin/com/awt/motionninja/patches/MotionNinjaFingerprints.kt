package com.awt.motionninja.patches

import app.morphe.patcher.Fingerprint

internal object IsProFingerprint : Fingerprint(
    definingClass = Constants.TRANSITION_CONFIG_CLASS,
    name = "isPro",
    returnType = "Z",
    parameters = emptyList(),
)

internal object IsProAvailableFingerprint : Fingerprint(
    definingClass = Constants.TRANSITION_CONFIG_CLASS,
    name = "isProAvailable",
    returnType = "Z",
    parameters = emptyList(),
)

internal object LicenseCheckFingerprint : Fingerprint(
    definingClass = Constants.AC_O_CLASS,
    name = "p",
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;"),
)