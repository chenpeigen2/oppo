package com.oplus.systemui.volume.utils.spotlight;

import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusVolumeButtonSpotLightHelper$invalidateRunnable$1 implements Runnable {
    public /* synthetic */ OplusVolumeButtonSpotLightHelper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusVolumeButtonSpotLightHelper oplusVolumeButtonSpotLightHelper = this.this$0;
        oplusVolumeButtonSpotLightHelper.pendingInvalidate = false;
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = oplusVolumeButtonSpotLightHelper.spotLightDrawable;
        if (cOUISpotLightEffectDrawable != null && cOUISpotLightEffectDrawable.mEnabled && cOUISpotLightEffectDrawable.getBounds().width() > 0 && cOUISpotLightEffectDrawable.getBounds().height() > 0) {
            this.this$0.host.invalidate();
        }
    }
}
