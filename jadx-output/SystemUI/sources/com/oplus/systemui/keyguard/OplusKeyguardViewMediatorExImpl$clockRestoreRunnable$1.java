package com.oplus.systemui.keyguard;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardViewMediatorExImpl$clockRestoreRunnable$1 implements Runnable {
    public /* synthetic */ OplusKeyguardViewMediatorExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl;
        int i;
        boolean z = ((KeyguardViewMediator) this.this$0.keyguardViewMediator.get()).mShowing;
        if (!z && (i = (oplusKeyguardViewMediatorExImpl = this.this$0).clockRestoreRetryCount) < 5) {
            oplusKeyguardViewMediatorExImpl.clockRestoreRetryCount = i + 1;
            oplusKeyguardViewMediatorExImpl.clockRestoreHandler.postDelayed(this, 200L);
        } else {
            this.this$0.clockRestoreRetryCount = 0;
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("clockRestoreRunnable: restore clock, isShowing=", "OplusKeyguardViewMediator", z);
            ((KeyguardStyleClockControllerImpl) this.this$0.keyguardStyleClockController.get()).setKeyguardClockViewRootVisibility(0, "tryStartOneShotLock restore");
        }
    }
}
