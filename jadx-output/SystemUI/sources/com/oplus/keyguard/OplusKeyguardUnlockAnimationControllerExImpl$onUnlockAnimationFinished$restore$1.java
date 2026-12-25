package com.oplus.keyguard;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardUnlockAnimationControllerExImpl$onUnlockAnimationFinished$restore$1 implements Runnable {
    public /* synthetic */ boolean $needSync;
    public /* synthetic */ OplusKeyguardUnlockAnimationControllerExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusKeyguardUnlockAnimationControllerExImpl.access$setShadeLeashAlpha(this.this$0, this.$needSync);
        this.this$0.shadeAlpha = 1.0f;
    }
}
