package com.oplus.systemui.subdisplay;

import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardViewController;
import com.android.systemui.bouncer.ui.BouncerView;
import com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$delegate$1;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubDisplayUiController$keyguardStated$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SubDisplayUiController this$0;

    public /* synthetic */ SubDisplayUiController$keyguardStated$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                SubDisplayUiController.access$registerListener(this.this$0);
                break;
            case 1:
                ((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitorLazy.get()).clearFingerprintRecognized();
                ((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitorLazy.get()).clearFaceRecognized();
                break;
            default:
                StatusBarKeyguardViewManager statusBarKeyguardViewManager = (StatusBarKeyguardViewManager) ((KeyguardViewController) this.this$0.keyguardViewController.get());
                BouncerView bouncerView = statusBarKeyguardViewManager.mPrimaryBouncerView;
                if (statusBarKeyguardViewManager.mPrimaryBouncerInteractor.isFullyShowing() && bouncerView.getDelegate() != null) {
                    KeyguardSecurityContainerController keyguardSecurityContainerController = ((KeyguardBouncerViewBinder$bind$delegate$1) bouncerView.getDelegate()).$securityContainerController;
                    keyguardSecurityContainerController.showPrimarySecurityScreen(false);
                    keyguardSecurityContainerController.onResume(1);
                    break;
                }
                break;
        }
    }
}
