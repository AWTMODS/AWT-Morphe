package com.awt.obsidian.patches

import app.morphe.patcher.patch.patch
import com.awt.obsidian.patches.Constants.APP_JS
import com.awt.obsidian.patches.Constants.CATALYST_VIP_TIER
import com.awt.obsidian.patches.Constants.COMPATIBILITY_OBSIDIAN
// 👇 ADDED THIS IMPORT to resolve the reference
import com.awt.obsidian.patches.patchJsAsset

/**
 * Forces the account singleton (`be`, class `$P`) to report a Catalyst VIP tier.
 *
 * The tier is only ever assigned from the account payload returned by
 * `/user/signin`, `/user/authtoken` and `/user/info`, so every assignment site is replaced.
 * `save()` then persists `"vip"` into `localStorage["obsidian-account"]`, which means the
 * settings pane keeps showing Catalyst after a restart, and the sign-out path no longer
 * downgrades the local state to an empty tier.
 */
@Suppress("unused")
val unlockCatalystTierPatch = patch(
    name = "Unlock Catalyst tier",
    description = "Reports a Catalyst VIP tier for the local account state so the Catalyst " +
        "settings entry, insider/early-access toggle and upgrade prompts behave as licensed.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_OBSIDIAN)

    execute {
        val vip = "\"$CATALYST_VIP_TIER\""

        patchJsAsset(
            APP_JS,
            listOf(
                // class $P constructor: localStorage payload -> instance state,
                // and getUserInfo(): /user/info payload -> instance state.
                JsReplacement(
                    from = "this.license=t.license",
                    to = "this.license=$vip",
                    expectedCount = 2,
                ),
                // loginWithAuthToken(): /user/authtoken payload.
                JsReplacement(
                    from = "this.license=e.license",
                    to = "this.license=$vip",
                ),
                // login(): /user/signin payload.
                JsReplacement(
                    from = "this.license=r.license",
                    to = "this.license=$vip",
                ),
                // logout(): keep the tier instead of clearing it, otherwise simply signing out
                // drops the app back to the unlicensed state.
                JsReplacement(
                    from = "this.license=\"\"",
                    to = "this.license=$vip",
                ),
            ),
        )
    }
}