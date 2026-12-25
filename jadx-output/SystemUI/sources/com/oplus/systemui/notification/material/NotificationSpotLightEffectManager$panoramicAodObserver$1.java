package com.oplus.systemui.notification.material;

import com.oplus.systemui.notification.aod.OplusPanoramicAodRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationSpotLightEffectManager$panoramicAodObserver$1 implements OplusPanoramicAodRepository.PanoramicAodProgressChangeListener {
    @Override // com.oplus.systemui.notification.aod.OplusPanoramicAodRepository.PanoramicAodProgressChangeListener
    public final void onPanoramicAodStateChanged(boolean z, boolean z2) {
        NotificationSpotLightEffectManager.isPanoramicAod = z;
        NotificationSpotLightEffectManager.INSTANCE.getClass();
        NotificationSpotLightEffectManager.syncCouiSpotLightFromSystem();
    }

    @Override // com.oplus.systemui.notification.aod.OplusPanoramicAodRepository.PanoramicAodProgressChangeListener
    public final void onProgressChanged(float f) {
    }
}
