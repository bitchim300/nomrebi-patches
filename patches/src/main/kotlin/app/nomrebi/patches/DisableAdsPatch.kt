package app.nomrebi.patches

import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly
import app.nomrebi.patches.shared.Constants.COMPATIBILITY_NOMREBI

/**
 * Disables interstitial ads in Nomrebi.
 *
 * Real ad path found in decompiled smali:
 * - WebBridge (Lah1;) methods loadInterstitialAds_()V,
 *   loadInterstitialAds_(String)V, showInterstitialAds_()Z
 *   delegate to the ad manager Lm3;.
 * - Lm3;->d(String)V loads interstitial using
 *   ca-app-pub-1026142164076922/2026502461 and .../3991643645
 *   via Lge0;->a(Context, String, Lw2;, Lhe0;)V.
 * - Lm3;->b()V starts preload; Lm3;->e()V handles consent/preload.
 *
 * Patches:
 * - WebBridge methods return early (no JS-triggered ads).
 * - Lm3; load/preload/consent methods return early.
 * - Lge0;->a(...) returns early as SDK-level safety net.
 */
val disableAdsPatch = patch(
    name = "Disable ads",
    description = "Blocks Nomrebi interstitial ad loading, preloading, and display.",
    default = true
) {
    compatibleWith(COMPATIBILITY_NOMREBI)

    execute {
        // WebBridge entry points
        WebBridgeLoadInterstitialNoArgFingerprint.method.returnEarly()
        WebBridgeLoadInterstitialStringFingerprint.method.returnEarly()
        WebBridgeShowInterstitialFingerprint.method.returnEarly(false)

        // Real ad manager (obfuscated Lm3;)
        AdManagerLoadInterstitialFingerprint.method.returnEarly()
        AdManagerPreloadFingerprint.method.returnEarly()
        AdManagerConsentFingerprint.method.returnEarly()

        // SDK-level safety net (obfuscated InterstitialAd.load wrapper)
        InterstitialLoadWrapperFingerprint.method.returnEarly()
    }
}
