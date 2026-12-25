package com.oplus.systemui.keyguard.customize;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.notification.mcs.OplusNotificationCommercializeControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusGLKgdBottomTipsController$updateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusGLKgdBottomTipsController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onDreamingStateChanged(boolean z) {
        OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController = this.this$0;
        if (!z && oplusGLKgdBottomTipsController.keyguardUpdateMonitor.isKeyguardVisible$1() && oplusGLKgdBottomTipsController.isFullyAwake && oplusGLKgdBottomTipsController.glMessageView.getVisibility() == 8 && oplusGLKgdBottomTipsController.affordanceTipsView.getVisibility() == 8) {
            OplusGLKgdBottomTipsController.refreshPermanentDisplay$default(oplusGLKgdBottomTipsController, "onDreamingStateChanged", 2);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardGoingAway() {
        this.this$0.hidePermanentDisplay("keyguardGoingAway");
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController = this.this$0;
        if (((KeyguardStateControllerImpl) oplusGLKgdBottomTipsController.keyguardStateController).mShowing) {
            OplusGLKgdBottomTipsController.access$updateTipsInfo(oplusGLKgdBottomTipsController, OplusNotificationCommercializeControl.KEY_KEYGUARD_SHOWING);
        }
        if (z) {
            OplusGLKgdBottomTipsController.refreshPermanentDisplay$default(oplusGLKgdBottomTipsController, "keyguardVisible", 6);
            return;
        }
        oplusGLKgdBottomTipsController.hidePermanentDisplay("keyguardNotVisible");
        if (oplusGLKgdBottomTipsController.isKgdNotificationCenter) {
            oplusGLKgdBottomTipsController.isKgdNotificationCenter = false;
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        OplusGLKgdBottomTipsController.refreshPermanentDisplay$default(this.this$0, "userSwitchComplete", 6);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        this.this$0.hidePermanentDisplay("userSwitching");
    }
}
