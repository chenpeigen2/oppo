package com.oplus.systemui.keyguard;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.notification.mcs.OplusNotificationCommercializeControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardTipsViewController$updateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusKeyguardTipsViewController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onDreamingStateChanged(boolean z) {
        OplusKeyguardTipsViewController oplusKeyguardTipsViewController = this.this$0;
        if (!z && ((KeyguardUpdateMonitor) oplusKeyguardTipsViewController.keyguardUpdateMonitor.get()).isKeyguardVisible$1() && oplusKeyguardTipsViewController.isFullyAwake && oplusKeyguardTipsViewController.oplusKeyguardTipsView.getVisibility() == 8) {
            oplusKeyguardTipsViewController.showTipsDelayMarqueue("onDreamingStateChanged");
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardGoingAway() {
        OplusKeyguardTipsViewController oplusKeyguardTipsViewController = this.this$0;
        oplusKeyguardTipsViewController.pictorialMediator.setSkipLockScreenUpdateForCaptionClick(false);
        oplusKeyguardTipsViewController.hideTips("onKeyguardGoingAway");
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        OplusKeyguardTipsViewController oplusKeyguardTipsViewController = this.this$0;
        if (((KeyguardStateControllerImpl) ((KeyguardStateController) oplusKeyguardTipsViewController.keyguardStateController.get())).mShowing) {
            OplusKeyguardTipsViewController.access$updateTipsInfo(oplusKeyguardTipsViewController, OplusNotificationCommercializeControl.KEY_KEYGUARD_SHOWING);
        }
        if (z) {
            oplusKeyguardTipsViewController.showTips("keyguardVisible", true);
            return;
        }
        oplusKeyguardTipsViewController.pictorialMediator.setSkipLockScreenUpdateForCaptionClick(false);
        oplusKeyguardTipsViewController.hideTips("keyguardNotVisible");
        if (oplusKeyguardTipsViewController.isKgdNotificationCenter) {
            oplusKeyguardTipsViewController.isKgdNotificationCenter = false;
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        this.this$0.showTips("onUserSwitchComplete", true);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        this.this$0.hideTips("onUserSwitching");
    }
}
