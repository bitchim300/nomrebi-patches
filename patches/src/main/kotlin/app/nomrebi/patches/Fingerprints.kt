package app.nomrebi.patches

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.string

object AdManagerLoadInterstitialFingerprint : Fingerprint(
    definingClass = "Lm3;",
    name = "d",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
    filters = listOf(
        string("ca-app-pub-1026142164076922/2026502461")
    )
)

object AdManagerPreloadFingerprint : Fingerprint(
    definingClass = "Lm3;",
    name = "b",
    returnType = "V",
    parameters = listOf()
)

object AdManagerConsentFingerprint : Fingerprint(
    definingClass = "Lm3;",
    name = "e",
    returnType = "V",
    parameters = listOf()
)

object WebBridgeLoadInterstitialNoArgFingerprint : Fingerprint(
    definingClass = "Lah1;",
    name = "loadInterstitialAds_",
    returnType = "V",
    parameters = listOf()
)

object WebBridgeLoadInterstitialStringFingerprint : Fingerprint(
    definingClass = "Lah1;",
    name = "loadInterstitialAds_",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;")
)

object WebBridgeShowInterstitialFingerprint : Fingerprint(
    definingClass = "Lah1;",
    name = "showInterstitialAds_",
    returnType = "Z",
    parameters = listOf()
)

object InterstitialLoadWrapperFingerprint : Fingerprint(
    definingClass = "Lge0;",
    name = "a",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;", "Ljava/lang/String;", "Lw2;", "Lhe0;")
)

object MainActivityPermissionPromptWFingerprint : Fingerprint(
    definingClass = "Linfo/simpleapi/simpleapi/MainActivity;",
    name = "w",
    returnType = "V",
    parameters = listOf(),
    filters = listOf(
        methodCall(
            definingClass = "Lk2;",
            name = "S"
        )
    )
)

object PostNotificationRequestFingerprint : Fingerprint(
    definingClass = "Lpd3;",
    name = "V3",
    returnType = "V",
    parameters = listOf("Landroid/app/Activity;", "Lhr1;"),
    filters = listOf(
        methodCall(
            definingClass = "Landroid/app/Activity;",
            name = "requestPermissions"
        )
    )
)

object ContactSyncUploadFingerprint : Fingerprint(
    definingClass = "Linfo/simpleapi/simpleapi/sync/ContactsSyncWorker;",
    name = "a",
    returnType = "Ljava/lang/Object;",
    parameters = listOf("Lso;"),
    filters = listOf(
        string("https://simpleapi.info/apps/numbers-info/sync.php?device_id=")
    )
)
