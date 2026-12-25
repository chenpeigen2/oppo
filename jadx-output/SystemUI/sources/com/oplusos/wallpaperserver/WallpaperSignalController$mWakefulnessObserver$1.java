package com.oplusos.wallpaperserver;

import com.android.systemui.keyguard.WakefulnessLifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WallpaperSignalController$mWakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ WallpaperSignalController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        this.this$0.onPowerDisplayEvent(3);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        this.this$0.onPowerDisplayEvent(1);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        this.this$0.onPowerDisplayEvent(2);
    }
}
