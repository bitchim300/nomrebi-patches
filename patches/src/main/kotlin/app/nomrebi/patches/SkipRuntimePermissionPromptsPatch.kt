package app.nomrebi.patches

import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly
import app.nomrebi.patches.shared.Constants.COMPATIBILITY_NOMREBI

val skipRuntimePermissionPromptsPatch = patch(
    name = "Skip runtime permission prompts",
    description = "Prevents automatic notification permission prompts and direct notification permission requests. Permissions remain declared and can be granted manually in Settings.",
    default = true
) {
    compatibleWith(COMPATIBILITY_NOMREBI)

    execute {
        MainActivityPermissionPromptWFingerprint.method.returnEarly()
        PostNotificationRequestFingerprint.method.returnEarly()
    }
}
