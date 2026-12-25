package com.oplus.systemui.shade;

import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusNotificationShadeWindowControllerExImpl$keyguardStateCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ OplusNotificationShadeWindowControllerExImpl this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardGoingAwayChanged() {
        OplusNotificationShadeWindowControllerExImpl oplusNotificationShadeWindowControllerExImpl = this.this$0;
        if (((KeyguardStateControllerImpl) ((KeyguardStateController) oplusNotificationShadeWindowControllerExImpl.keyguardStateController.get())).mKeyguardGoingAway) {
            oplusNotificationShadeWindowControllerExImpl.delayCancelUxForUnlockScene = true;
            oplusNotificationShadeWindowControllerExImpl.context.getMainThreadHandler().removeCallbacks(oplusNotificationShadeWindowControllerExImpl.timeoutUnlockSceneDelayRunnable);
            oplusNotificationShadeWindowControllerExImpl.context.getMainThreadHandler().postDelayed(oplusNotificationShadeWindowControllerExImpl.timeoutUnlockSceneDelayRunnable, 3000L);
        }
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        OplusNotificationShadeWindowControllerExImpl oplusNotificationShadeWindowControllerExImpl = this.this$0;
        if (!((KeyguardStateControllerImpl) ((KeyguardStateController) oplusNotificationShadeWindowControllerExImpl.keyguardStateController.get())).mShowing || ((KeyguardStateControllerImpl) ((KeyguardStateController) oplusNotificationShadeWindowControllerExImpl.keyguardStateController.get())).mKeyguardGoingAway) {
            return;
        }
        oplusNotificationShadeWindowControllerExImpl.delayCancelUxForUnlockScene = false;
        oplusNotificationShadeWindowControllerExImpl.context.getMainThreadHandler().removeCallbacks(oplusNotificationShadeWindowControllerExImpl.timeoutUnlockSceneDelayRunnable);
    }
}
