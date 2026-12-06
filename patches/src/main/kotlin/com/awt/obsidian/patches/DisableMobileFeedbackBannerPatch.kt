package com.awt.obsidian.patches

import app.morphe.patcher.patch.patch
import com.awt.obsidian.patches.Constants.APP_JS
import com.awt.obsidian.patches.Constants.COMPATIBILITY_OBSIDIAN
// 👇 ADDED THIS IMPORT to resolve the reference to patchJsAsset
import com.awt.obsidian.patches.patchJsAsset

/**
 * Disables the mobile "tell us what you think" banner.
 *
 * `shouldShow()` decides whether the banner is displayed from the `didProvideMobileFeedback`
 * localStorage flag, the online state, and vault statistics. An early `return false` keeps the
 * remaining statements in the function untouched (unreachable but syntactically intact) instead
 * of cutting the method body out, which would be far more fragile across app versions.
 */
@Suppress("unused")
val disableMobileFeedbackBannerPatch = patch(
    name = "Disable mobile feedback banner",
    description = "Hides the periodic mobile feedback banner that is shown above the editor.",
    default = false,
) {
    compatibleWith(COMPATIBILITY_OBSIDIAN)

    execute {
        patchJsAsset(
            APP_JS,
            listOf(
                JsReplacement(
                    from = "async shouldShow(){let{app:t}=this;" +
                        "if(!navigator.onLine||localStorage.getItem(xU))return!1;",
                    to = "async shouldShow(){return!1;let{app:t}=this;" +
                        "if(!navigator.onLine||localStorage.getItem(xU))return!1;",
                ),
            ),
        )
    }
}