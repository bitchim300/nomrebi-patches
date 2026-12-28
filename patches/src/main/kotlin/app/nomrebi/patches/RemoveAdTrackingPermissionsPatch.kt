package app.nomrebi.patches

import app.morphe.patcher.patch.document
import app.morphe.patcher.patch.patch
import app.nomrebi.patches.shared.Constants.COMPATIBILITY_NOMREBI
import org.w3c.dom.Element

val removeAdTrackingPermissionsPatch = patch(
    name = "Remove ad tracking permissions",
    description = "Remove ad tracking permissions from the manifest.",
    default = true
) {
    compatibleWith(COMPATIBILITY_NOMREBI)

    execute {
        val adTrackingPermissions = setOf(
            "com.google.android.gms.permission.AD_ID",
            "android.permission.ACCESS_ADSERVICES_AD_ID",
            "android.permission.ACCESS_ADSERVICES_ATTRIBUTION",
            "android.permission.ACCESS_ADSERVICES_TOPICS"
        )
        val androidNs = "http://schemas.android.com/apk/res/android"
        document("AndroidManifest.xml").use { xml ->
            val nodes = xml.getElementsByTagName("uses-permission")
            (0 until nodes.length)
                .map { nodes.item(it) as Element }
                .filter {
                    val name = it.getAttributeNS(androidNs, "name").orEmpty().ifEmpty { it.getAttribute("android:name") }
                    name in adTrackingPermissions
                }
                .forEach { it.parentNode?.removeChild(it) }
        }
    }
}
