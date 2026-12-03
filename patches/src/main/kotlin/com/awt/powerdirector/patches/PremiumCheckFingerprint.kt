
package com.awt.powerdirector.patches

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.string

internal object PremiumCheckFingerprint : Fingerprint(
    definingClass = Constants.PREMIUM_CHECK_CLASS,
    name = "v",
    returnType = "Z",
    parameters = emptyList()
)