package com.oplus.systemui.notification.lockscreen.statemanager;

import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplus.systemui.notification.aod.OplusPanoramicAodRepository;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LockScreenNotificationExtStateManager$wakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ LockScreenNotificationExtStateManager this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager = this.this$0;
        if (((OplusPanoramicAodRepository) lockScreenNotificationExtStateManager.oplusPanoramicAodRepository.get()).getSwitchAodEnable() || !lockScreenNotificationExtStateManager.isTopStackState()) {
            return;
        }
        lockScreenNotificationExtStateManager.collapseExpandedNotifications("onFinishedGoingToSleep");
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager = this.this$0;
        if (((OplusPanoramicAodRepository) lockScreenNotificationExtStateManager.oplusPanoramicAodRepository.get()).getSwitchAodEnable() && lockScreenNotificationExtStateManager.isTopStackState()) {
            lockScreenNotificationExtStateManager.collapseExpandedNotifications("onStartedGoingToSleep");
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager = this.this$0;
        LockScreenNotificationExtStateManager.Companion companion = LockScreenNotificationExtStateManager.Companion;
        lockScreenNotificationExtStateManager.updateKeyguardFpSuppressionState();
    }
}
