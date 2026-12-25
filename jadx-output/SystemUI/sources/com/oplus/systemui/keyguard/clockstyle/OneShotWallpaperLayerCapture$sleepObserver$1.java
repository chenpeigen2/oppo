package com.oplus.systemui.keyguard.clockstyle;

import com.android.systemui.keyguard.WakefulnessLifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OneShotWallpaperLayerCapture$sleepObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ OneShotWallpaperLayerCapture this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        OneShotWallpaperLayerCapture.access$maybeStartForSleep(this.this$0);
    }
}
