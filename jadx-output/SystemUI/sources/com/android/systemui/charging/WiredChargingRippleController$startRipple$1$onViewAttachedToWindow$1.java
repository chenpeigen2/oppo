package com.android.systemui.charging;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WiredChargingRippleController$startRipple$1$onViewAttachedToWindow$1 implements Runnable {
    public /* synthetic */ WiredChargingRippleController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.windowManager.removeView(this.this$0.getRippleView());
    }
}
