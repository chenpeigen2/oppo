package com.oplus.systemui.aod.anim;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1$onDraw$1 implements Runnable {
    public /* synthetic */ OplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1 $expected;
    public /* synthetic */ int $expectedGeneration;
    public /* synthetic */ OplusAODMaskAnimController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.this$0.pendingMaskOnDrawListener != this.$expected) {
            return;
        }
        this.this$0.runPendingShadeReshowActions(this.$expectedGeneration, "mask_onDraw");
    }
}
