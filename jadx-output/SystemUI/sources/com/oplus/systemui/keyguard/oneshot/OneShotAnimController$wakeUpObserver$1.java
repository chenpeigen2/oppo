package com.oplus.systemui.keyguard.oneshot;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplus.systemui.keyguard.oneshot.data.OneShotState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OneShotAnimController$wakeUpObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ OneShotAnimController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        if (this.this$0.isNeedRefreshOneshotSupport) {
            this.this$0.setNeedRefreshOneshotSupport(false);
            this.this$0.updateWillLauncherSupportRapidUnlockOneShot();
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        this.this$0.isFullyAwake = true;
        if (!this.this$0.pendingAodSettleAfterLockStart || ((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitor.get()).mKeyguardShowing) {
            return;
        }
        this.this$0.pendingAodSettleAfterLockStart = false;
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        this.this$0.isFullyAwake = false;
        if (this.this$0.isOneShotEnabled() && !((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitor.get()).mKeyguardShowing) {
            this.this$0.setNeedRefreshOneshotSupport(true);
        }
        if (this.this$0.isOneShotFeatureEnabled() && !((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitor.get()).mKeyguardShowing) {
            OneShotAnimController oneShotAnimController = this.this$0;
            if (oneShotAnimController.willLauncherSupportOneShot) {
                OneShotState oneShotState = oneShotAnimController.getOneShotState();
                OneShotState oneShotState2 = OneShotState.IDLE;
                OneShotAnimController oneShotAnimController2 = this.this$0;
                if (oneShotState == oneShotState2) {
                    oneShotAnimController2.resetWillLauncherSupportRapidUnlockOneShot();
                } else if (oneShotAnimController2.getOneShotState() == OneShotState.UNLOCK_ANIM_LAUNCHER) {
                    removeMessages(3000);
                    OneShotAnimController.access$sendMsgAskOneshotSupport(this.this$0);
                }
            }
        }
        this.this$0.handleSleepOrOccluded("onStartedGoingToSleep");
    }
}
