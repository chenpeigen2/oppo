package com.oplus.keyguard;

import com.android.keyguard.OplusLegacyLockIconViewController;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplusos.keyguard.OplusLockIconViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusLockIconViewControllerExImpl$wakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ OplusLockIconViewControllerExImpl this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        this.this$0.isSleep = true;
        OplusLockIconViewController oplusLockIconViewController = this.this$0.oplusLockIconViewController;
        if (oplusLockIconViewController != null) {
            ((OplusLegacyLockIconViewController) oplusLockIconViewController).updateVisibility$2();
        }
        this.this$0.mainHandler.post(this.this$0.hideToastRunnable);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        this.this$0.isSleep = false;
        OplusLockIconViewController oplusLockIconViewController = this.this$0.oplusLockIconViewController;
        if (oplusLockIconViewController != null) {
            ((OplusLegacyLockIconViewController) oplusLockIconViewController).updateVisibility$2();
        }
    }
}
