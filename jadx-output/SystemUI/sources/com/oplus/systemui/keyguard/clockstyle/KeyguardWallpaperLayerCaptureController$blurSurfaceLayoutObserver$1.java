package com.oplus.systemui.keyguard.clockstyle;

import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardWallpaperLayerCaptureController$blurSurfaceLayoutObserver$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ KeyguardWallpaperLayerCaptureController this$0;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.this$0.syncCapture("blurSurfaceLayout", false);
    }
}
