package com.awt.obsidian.patches

import app.morphe.patcher.patch.resourceFile
import java.io.File

/**
 * A single literal replacement inside a JavaScript asset.
 *
 * @property from The exact source snippet. Must match the unminified/minified bundle byte for byte.
 * @property to The replacement snippet.
 * @property expectedCount How many times [from] must occur. Anything else aborts the patch,
 * so a new app version fails loudly instead of silently producing a broken bundle.
 */
internal data class JsReplacement(
    val from: String,
    val to: String,
    val expectedCount: Int = 1,
)

/**
 * Applies literal replacements to a JavaScript file inside the APK.
 *
 * Uses [resourceFile] with `copy = false`, which hands back the decoded APK entry as a plain
 * [java.io.File] and writes it back untouched by the resource compiler, so `assets/**` can be
 * edited the same way `res/**` XML is.
 */
internal fun patchJsAsset(path: String, replacements: List<JsReplacement>) {
    val file: File = resourceFile(path, copy = false)
    require(file.isFile) { "Asset not found in APK: $path" }

    val original = file.readText()
    var patched = original

    replacements.forEach { replacement ->
        val count = patched.countOccurrences(replacement.from)
        check(count == replacement.expectedCount) {
            "Expected ${replacement.expectedCount} occurrence(s) in $path but found $count for:\n" +
                "${replacement.from}\n" +
                "The bundle does not look like Obsidian 1.15.1, refusing to produce a broken APK."
        }
        patched = patched.replace(replacement.from, replacement.to)
    }

    check(patched != original) { "No replacement was applied to $path" }

    file.writeText(patched)
}

private fun String.countOccurrences(needle: String): Int {
    var fromIndex = 0
    var found = 0
    while (true) {
        val index = indexOf(needle, fromIndex)
        if (index < 0) return found
        found++
        fromIndex = index + needle.length
    }
}