package com.oplus.systemui.keyguard.gradientmask;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardGradientMaskController$maskViewFadeInTask$1 implements Runnable {
    public /* synthetic */ OplusKeyguardGradientMaskController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.renderingMaskState.setMaskAlpha(1.0f);
        this.this$0.updateMaskViewState("restoreWhenOrientationChanged", true);
    }
}
