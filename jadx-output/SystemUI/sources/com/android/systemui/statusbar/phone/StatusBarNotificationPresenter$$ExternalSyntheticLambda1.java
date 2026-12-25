package com.android.systemui.statusbar.phone;

import com.android.systemui.shade.QuickSettingsController;
import com.android.systemui.statusbar.SysuiStatusBarStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class StatusBarNotificationPresenter$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarNotificationPresenter f$0;

    public /* synthetic */ StatusBarNotificationPresenter$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        StatusBarNotificationPresenter statusBarNotificationPresenter = this.f$0;
        switch (i) {
            case 0:
                SysuiStatusBarStateController sysuiStatusBarStateController = statusBarNotificationPresenter.mStatusBarStateController;
                QuickSettingsController quickSettingsController = statusBarNotificationPresenter.mQsController;
                if (!statusBarNotificationPresenter.mPanelExpansionInteractor.isTracking() && !quickSettingsController.getExpanded()) {
                    if ((!quickSettingsController.isQsVisible() || (statusBarNotificationPresenter.mSysUiState.getFlags() & 32768) == 0) && sysuiStatusBarStateController.getState() == 2 && !statusBarNotificationPresenter.isCollapsing()) {
                        sysuiStatusBarStateController.setState(1);
                        break;
                    }
                }
                break;
            default:
                if (statusBarNotificationPresenter.mNsslController.getNotificationListContainer().hasPulsingNotifications() && !statusBarNotificationPresenter.mHeadsUpManager.hasNotifications()) {
                    statusBarNotificationPresenter.mDozeScrimController.mPulseOut.run();
                    break;
                }
                break;
        }
    }
}
