package app.nomrebi.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

/**
 * Compatibility for the Nomrebi app (info.simpleapi.simpleapi, version 58.2).
 *
 * The version declaration is the version the patches were developed against.
 */
object Constants {
    val COMPATIBILITY_NOMREBI = Compatibility(
        name = "Nomrebi",
        packageName = "info.simpleapi.simpleapi",
        apkFileType = ApkFileType.XAPK,
        appIconColor = 0xFF3300,
        targets = listOf(
            AppTarget(
                version = "58.2"
            )
        )
    )
}
