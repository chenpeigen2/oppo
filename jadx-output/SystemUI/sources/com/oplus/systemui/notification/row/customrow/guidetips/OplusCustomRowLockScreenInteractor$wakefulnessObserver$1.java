package com.oplus.systemui.notification.row.customrow.guidetips;

import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusCustomRowLockScreenInteractor$wakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ OplusCustomRowLockScreenInteractor this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        ILockScreenExtStateController iLockScreenExtStateController;
        OplusCustomRowLockScreenInteractor oplusCustomRowLockScreenInteractor = this.this$0;
        if (((StatusBarStateController) oplusCustomRowLockScreenInteractor.statusBarStateController.get()).getState() == 1 && (iLockScreenExtStateController = (ILockScreenExtStateController) oplusCustomRowLockScreenInteractor.lockScreenExtStateController.get()) != null && iLockScreenExtStateController.isStackState()) {
            OplusCustomRowLockScreenInteractor.access$seedlingCardExposedOnLockScreen(oplusCustomRowLockScreenInteractor);
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
    }
}
