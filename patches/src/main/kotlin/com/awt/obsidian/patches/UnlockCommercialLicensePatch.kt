package com.awt.obsidian.patches

import app.morphe.patcher.patch.patch
import com.awt.obsidian.patches.Constants.APP_JS
import com.awt.obsidian.patches.Constants.COMPATIBILITY_OBSIDIAN
// 👇 ADDED THIS IMPORT to resolve the reference
import com.awt.obsidian.patches.patchJsAsset

/**
 * Makes the commercial license key always validate.
 *
 * `checkBizKey()` normally POSTs the key to `/subscription/business` and only keeps the key when
 * the server answers. The whole method body is replaced with a local success, so any key entered
 * under Settings -> Account -> Commercial license is accepted, with a long expiry and no seat cap.
 */
@Suppress("unused")
val unlockCommercialLicensePatch = patch(
    name = "Unlock commercial license",
    description = "Skips the /subscription/business validation call and accepts any commercial " +
        "license key entered in the account settings.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_OBSIDIAN)

    execute {
        patchJsAsset(
            APP_JS,
            listOf(
                JsReplacement(
                    from = "async checkBizKey(){if(this.key)try{let t=await sj(this.key);" +
                        "this.keyValidation=\"valid\",this.company=t.company,this.expiry=t.expiry," +
                        "this.seats=t.seats,this.save()}catch(t){t instanceof Hs&&" +
                        "(this.key=null,this.keyValidation=t.error,this.save())}}",
                    to = "async checkBizKey(){if(this.key){" +
                        "this.keyValidation=\"valid\",this.company=\"Obsidian\",this.seats=99," +
                        "this.expiry=Date.now()+315360000000,this.save()}}",
                ),
            ),
        )
    }
}