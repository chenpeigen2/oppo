package com.oplus.systemui.notification.lockscreen.immersive;

import android.view.Choreographer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusImmersiveBgContainer$suppressAlphaCallback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ OplusImmersiveBgContainer this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.this$0.getSuppressSurfaceViewAlpha() && this.this$0.isAttachedToWindow()) {
            this.this$0.applySuppressedSurfaceIfNeeded();
            Choreographer.getInstance().postFrameCallback(this);
        }
    }
}
