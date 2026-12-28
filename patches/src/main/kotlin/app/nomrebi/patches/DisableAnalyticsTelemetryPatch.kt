package app.nomrebi.patches

import app.morphe.patcher.patch.document
import app.morphe.patcher.patch.patch
import app.nomrebi.patches.shared.Constants.COMPATIBILITY_NOMREBI
import org.w3c.dom.Element

val disableAnalyticsTelemetryPatch = patch(
    name = "Disable analytics/telemetry",
    description = "Disable Firebase Analytics and Crashlytics.",
    default = true
) {
    compatibleWith(COMPATIBILITY_NOMREBI)

    execute {
        document("AndroidManifest.xml").use { xml ->
            val application = xml.getElementsByTagName("application").item(0) as? Element ?: return@use
            val androidNs = "http://schemas.android.com/apk/res/android"
            mapOf(
                "firebase_analytics_collection_deactivated" to "true",
                "firebase_crashlytics_collection_enabled" to "false"
            ).forEach { (key, value) ->
                application.appendChild(
                    xml.createElement("meta-data").apply {
                        setAttributeNS(androidNs, "android:name", key)
                        setAttributeNS(androidNs, "android:value", value)
                    }
                )
            }
        }
    }
}
