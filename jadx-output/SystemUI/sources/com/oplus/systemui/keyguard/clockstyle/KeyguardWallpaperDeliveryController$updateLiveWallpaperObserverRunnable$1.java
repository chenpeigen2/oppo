package com.oplus.systemui.keyguard.clockstyle;

import com.android.keyguard.KeyguardUpdateMonitor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardWallpaperDeliveryController$updateLiveWallpaperObserverRunnable$1 implements Runnable {
    public /* synthetic */ KeyguardWallpaperDeliveryController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardWallpaperDeliveryController keyguardWallpaperDeliveryController = this.this$0;
        keyguardWallpaperDeliveryController.setLiveWallpaperBitmapFactoryObserver(((KeyguardUpdateMonitor) keyguardWallpaperDeliveryController.keyguardUpdateMonitor.get()).isKeyguardVisible$1());
    }
}
