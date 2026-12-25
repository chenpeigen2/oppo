package com.oplus.keyguard;

import android.view.Choreographer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardUnlockAnimationControllerExImpl$setShadeLeashAlpha$1 implements Choreographer.FrameCallback {
    public /* synthetic */ boolean $syncRt;
    public /* synthetic */ OplusKeyguardUnlockAnimationControllerExImpl this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        OplusKeyguardUnlockAnimationControllerExImpl.setShadeLeashAlpha$applyAlpha(this.this$0, this.$syncRt);
    }
}
