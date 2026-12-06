package com.awt.obsidian.patches

import app.morphe.patcher.patch.resourceFile
import java.io.File

/**
 * A single literal replacement inside a JavaScript asset.
 */
internal data class JsReplacement(
    val from: String,
    val to: String,
    val expectedCount: Int = 1,
)

/**
 * Applies literal replacements to a JavaScript file inside the APK.
 */
internal fun patchJsAsset(path: String, replacements: List<JsReplacement>) {
    // Use the Morphe DSL block syntax
    resourceFile(path, copy = false) { file ->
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