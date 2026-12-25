package com.oplus.systemui.shade;

import android.content.res.Resources;
import com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationPanelViewControllerExImp$keyguardStateCallback$1 implements KeyguardStateController.Callback, OplusKeyguardStateControllerEx.Callback {
    public /* synthetic */ NotificationPanelViewControllerExImp this$0;

    @Override // com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx.Callback
    public final void onKeyguardFpSuppressStateChanged(boolean z) {
        NotificationPanelViewControllerExImp notificationPanelViewControllerExImp = this.this$0;
        if (((KeyguardStateController) notificationPanelViewControllerExImp.keyguardStateController.get()).isVisible()) {
            notificationPanelViewControllerExImp.sharedNotificationContainerViewModel.notificationStackChanged();
        }
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() throws Resources.NotFoundException {
        NotificationPanelViewControllerExImp notificationPanelViewControllerExImp = this.this$0;
        if (!((KeyguardStateController) notificationPanelViewControllerExImp.keyguardStateController.get()).isVisible()) {
            ((OplusKeyguardBottomAreaControllerEx) notificationPanelViewControllerExImp.keyguardBottomAreaControllerEx.get()).removeBottomAreaHeightListener(notificationPanelViewControllerExImp.keyguardBottomAreaHeightListener);
            NotificationPanelViewControllerExImp.access$removeFingerprintVisibilityListener(notificationPanelViewControllerExImp);
        } else {
            notificationPanelViewControllerExImp.updateLockscreenNotificationBottomPadding();
            ((OplusKeyguardBottomAreaControllerEx) notificationPanelViewControllerExImp.keyguardBottomAreaControllerEx.get()).addBottomAreaHeightListener(notificationPanelViewControllerExImp.keyguardBottomAreaHeightListener);
            ((OplusBiometricAuthController) notificationPanelViewControllerExImp.oplusBiometricAuthControllerLazy.get()).addVisibilityListener(notificationPanelViewControllerExImp.fpVisibilityListener);
        }
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onUnlockedChanged() {
        NotificationPanelViewControllerExImp notificationPanelViewControllerExImp = this.this$0;
        if (((KeyguardStateController) notificationPanelViewControllerExImp.keyguardStateController.get()).isVisible()) {
            notificationPanelViewControllerExImp.sharedNotificationContainerViewModel.notificationStackChanged();
        }
    }
}
