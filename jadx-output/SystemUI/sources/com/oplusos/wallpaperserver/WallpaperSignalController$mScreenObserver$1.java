package com.oplusos.wallpaperserver;

import com.android.systemui.keyguard.ScreenLifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WallpaperSignalController$mScreenObserver$1 implements ScreenLifecycle.Observer {
    public /* synthetic */ WallpaperSignalController this$0;

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOff() {
        this.this$0.onPowerDisplayEvent(4);
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        this.this$0.onPowerDisplayEvent(3);
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOff() {
        this.this$0.onPowerDisplayEvent(6);
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOn() {
        this.this$0.onPowerDisplayEvent(5);
    }
}
