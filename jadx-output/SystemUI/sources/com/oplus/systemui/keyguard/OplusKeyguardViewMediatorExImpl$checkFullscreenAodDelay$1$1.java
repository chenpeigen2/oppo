package com.oplus.systemui.keyguard;

import com.android.systemui.keyguard.KeyguardViewMediator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardViewMediatorExImpl$checkFullscreenAodDelay$1$1 implements Runnable {
    public /* synthetic */ KeyguardViewMediator $it;
    public /* synthetic */ int $sequence;
    public /* synthetic */ OplusKeyguardViewMediatorExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardViewMediator keyguardViewMediator = this.$it;
        keyguardViewMediator.getClass();
        KeyguardViewMediator keyguardViewMediator2 = this.$it;
        int i = this.$sequence;
        synchronized (keyguardViewMediator) {
            if (keyguardViewMediator2.getDelayedShowingSequence() == i) {
                keyguardViewMediator2.doKeyguardLocked(null, true);
            }
        }
        this.$it.setLockedLater(false);
        this.this$0.setLockLaterForFullscreenAod(false);
        this.this$0.setLockLater(false);
    }
}
