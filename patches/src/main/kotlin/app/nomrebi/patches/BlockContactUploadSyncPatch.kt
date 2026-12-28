package app.nomrebi.patches

import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly
import app.nomrebi.patches.shared.Constants.COMPATIBILITY_NOMREBI

/**
 * Optional: blocks contact upload sync to simpleapi.info.
 *
 * Evidence:
 * smali/info/simpleapi/simpleapi/sync/ContactsSyncWorker.smali
 * .method public final a(Lso;)Ljava/lang/Object;
 * contains const-string
 * "https://simpleapi.info/apps/numbers-info/sync.php?device_id="
 *
 * WARNING: This also skips the read-only contact read in the same worker
 * and can reduce server-side caller-ID coverage.
 * Disabled by default.
 */
val blockContactUploadSyncPatch = patch(
    name = "Block contact upload sync",
    description = "Prevents uploading contacts to simpleapi.info sync.php. May reduce server-side caller-ID coverage.",
    default = false
) {
    compatibleWith(COMPATIBILITY_NOMREBI)

    execute {
        ContactSyncUploadFingerprint.method.returnEarly(null)
    }
}
