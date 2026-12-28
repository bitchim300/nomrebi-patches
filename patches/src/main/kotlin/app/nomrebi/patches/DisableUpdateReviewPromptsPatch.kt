package app.nomrebi.patches

import app.morphe.patcher.patch.patch
import app.nomrebi.patches.shared.Constants.COMPATIBILITY_NOMREBI

// Findings: no InAppUpdate / ReviewManager / requestReviewFlow / rateApp / AppUpdateManager
// call sites or classes were found in the decompiled smali (searched for
// "InAppUpdate", "ReviewManager", "requestReviewFlow", "rateApp", "AppUpdateManager").
// Play Core only contains the internal appupdate protocol interface names as strings.
// This patch is therefore a documented no-op placeholder.

val disableUpdateReviewPromptsPatch = patch(
    name = "Disable update/review prompts",
    description = "Disable update/review prompts.",
    default = false
) {
    compatibleWith(COMPATIBILITY_NOMREBI)

    execute {
        // No matching fingerprint exists for this app version; nothing to patch.
    }
}
