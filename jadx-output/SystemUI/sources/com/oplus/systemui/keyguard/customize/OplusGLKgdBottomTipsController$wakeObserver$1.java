package com.oplus.systemui.keyguard.customize;

import com.android.systemui.keyguard.WakefulnessLifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusGLKgdBottomTipsController$wakeObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ OplusGLKgdBottomTipsController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController = this.this$0;
        OplusGLKgdBottomTipsController.access$dismissAffordanceTip(oplusGLKgdBottomTipsController, "goToSleep");
        oplusGLKgdBottomTipsController.hidePermanentDisplay("goToSleep");
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController = this.this$0;
        oplusGLKgdBottomTipsController.isFullyAwake = true;
        OplusGLKgdBottomTipsController.access$dismissAffordanceTip(oplusGLKgdBottomTipsController, "wakeUp");
        if (!oplusGLKgdBottomTipsController.keyguardUpdateMonitor.isKeyguardVisible$1() || oplusGLKgdBottomTipsController.keyguardUpdateMonitor.mIsDreaming) {
            return;
        }
        OplusGLKgdBottomTipsController.refreshPermanentDisplay$default(oplusGLKgdBottomTipsController, "finishedWakingUp", 2);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController = this.this$0;
        oplusGLKgdBottomTipsController.isFullyAwake = false;
        OplusGLKgdBottomTipsController.access$dismissAffordanceTip(oplusGLKgdBottomTipsController, "goingToSleep");
    }
}
