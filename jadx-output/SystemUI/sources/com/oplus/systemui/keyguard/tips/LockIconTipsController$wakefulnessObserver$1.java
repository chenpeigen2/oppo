package com.oplus.systemui.keyguard.tips;

import android.animation.AnimatorSet;
import com.android.systemui.keyguard.WakefulnessLifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LockIconTipsController$wakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ LockIconTipsController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        LockIconTipsController lockIconTipsController = this.this$0;
        lockIconTipsController.tipsQueue.clear();
        lockIconTipsController.lastShowTime = 0L;
        AnimatorSet animatorSet = lockIconTipsController.showTipsAnimSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = lockIconTipsController.hideTipsAnimSet;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        LockIconTipsController.access$forceResetTips(this.this$0);
    }
}
