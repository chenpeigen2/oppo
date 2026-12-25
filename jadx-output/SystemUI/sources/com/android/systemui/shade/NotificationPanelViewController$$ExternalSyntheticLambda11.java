package com.android.systemui.shade;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.phone.TapAgainView;
import com.android.systemui.statusbar.phone.TapAgainViewController;
import com.android.systemui.statusbar.phone.TapAgainViewController$$ExternalSyntheticLambda0;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.oplus.systemui.shade.NotificationPanelViewControllerExImp;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda11 implements FalsingManager.FalsingTapListener {
    public /* synthetic */ NotificationPanelViewController f$0;

    @Override // com.android.systemui.plugins.FalsingManager.FalsingTapListener
    public final void onAdditionalTapRequired() throws Resources.NotFoundException {
        NotificationPanelViewController notificationPanelViewController = this.f$0;
        NotificationPanelViewControllerEx notificationPanelViewControllerEx = notificationPanelViewController.mExt;
        SysuiStatusBarStateController sysuiStatusBarStateController = notificationPanelViewController.mStatusBarStateController;
        if (sysuiStatusBarStateController.getState() == 2) {
            notificationPanelViewControllerEx.getClass();
            if (!(notificationPanelViewControllerEx instanceof NotificationPanelViewControllerExImp)) {
                TapAgainViewController tapAgainViewController = notificationPanelViewController.mTapAgainViewController;
                ExecutorImpl.ExecutionToken executionToken = tapAgainViewController.mHideCanceler;
                if (executionToken != null) {
                    executionToken.run();
                }
                ((TapAgainView) tapAgainViewController.mView).animateIn();
                DelayableExecutor delayableExecutor = tapAgainViewController.mDelayableExecutor;
                TapAgainViewController$$ExternalSyntheticLambda0 tapAgainViewController$$ExternalSyntheticLambda0 = new TapAgainViewController$$ExternalSyntheticLambda0();
                tapAgainViewController$$ExternalSyntheticLambda0.f$0 = tapAgainViewController;
                VarHandle.storeStoreFence();
                tapAgainViewController.mHideCanceler = delayableExecutor.executeDelayed(tapAgainViewController$$ExternalSyntheticLambda0, tapAgainViewController.mDoubleTapTimeMs);
            }
        } else {
            notificationPanelViewController.mKeyguardIndicationController.showTransientIndication(R.string.notification_tap_again);
        }
        if (sysuiStatusBarStateController.isDozing()) {
            return;
        }
        notificationPanelViewControllerEx.getClass();
        if (notificationPanelViewControllerEx instanceof NotificationPanelViewControllerExImp) {
            return;
        }
        notificationPanelViewController.performHapticFeedback(17);
    }
}
