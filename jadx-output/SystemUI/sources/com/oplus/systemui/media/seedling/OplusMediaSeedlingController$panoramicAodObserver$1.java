package com.oplus.systemui.media.seedling;

import com.oplus.systemui.notification.aod.OplusPanoramicAodRepository;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusMediaSeedlingController$panoramicAodObserver$1 implements OplusPanoramicAodRepository.PanoramicAodProgressChangeListener {
    public /* synthetic */ OplusMediaSeedlingController this$0;

    @Override // com.oplus.systemui.notification.aod.OplusPanoramicAodRepository.PanoramicAodProgressChangeListener
    public final void onPanoramicAodStateChanged(boolean z, boolean z2) {
        OplusNotificationLogger.logMediaSeedling("OplusMediaSeedlingController", "panoramicAodObserver isPanoramicAod=" + z + " shouldUpdateUi=" + z2);
        ((MediaSeedling) this.this$0.mediaSeedling.get()).setPanoramicAod(z && z2);
    }

    @Override // com.oplus.systemui.notification.aod.OplusPanoramicAodRepository.PanoramicAodProgressChangeListener
    public final void onProgressChanged(float f) {
    }
}
