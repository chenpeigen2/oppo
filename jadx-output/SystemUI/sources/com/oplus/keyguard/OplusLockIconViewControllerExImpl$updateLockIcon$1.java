package com.oplus.keyguard;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusLockIconViewControllerExImpl$updateLockIcon$1 implements Runnable {
    public /* synthetic */ int $newState;
    public /* synthetic */ int $oldState;
    public /* synthetic */ OplusLockIconViewControllerExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.updateAnimation(this.$oldState, this.$newState, 0);
    }
}
