package com.android.systemui.shade;

import com.android.systemui.statusbar.phone.CentralSurfaces;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationPanelViewController f$0;

    public /* synthetic */ NotificationPanelViewController$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OplusSeparateNotificationAndQSEx separateNotificationAndQS;
        switch (this.$r8$classId) {
            case 0:
                NotificationPanelViewController notificationPanelViewController = this.f$0;
                boolean z = NotificationPanelViewController.DEBUG_LOGCAT;
                notificationPanelViewController.collapse(false, 1.0f, "updateTransition");
                break;
            case 1:
                NotificationPanelViewController notificationPanelViewController2 = this.f$0;
                boolean z2 = NotificationPanelViewController.DEBUG_LOGCAT;
                notificationPanelViewController2.updateClockAppearance();
                break;
            case 2:
                NotificationPanelViewController notificationPanelViewController3 = this.f$0;
                notificationPanelViewController3.fling("collapse delay", 0.0f, false, false, notificationPanelViewController3.mNextCollapseSpeedUpFactor);
                break;
            case 3:
                NotificationPanelViewController.$r8$lambda$NKjDHD0r6nOlHgcztKF9uAro84M(this.f$0);
                break;
            case 4:
                NotificationPanelViewController notificationPanelViewController4 = this.f$0;
                boolean z3 = NotificationPanelViewController.DEBUG_LOGCAT;
                if (notificationPanelViewController4.getExpandedFraction() == 0.0f) {
                    notificationPanelViewController4.mExt.delayExpandedRunnable(notificationPanelViewController4.mHideExpandedRunnable);
                    break;
                }
                break;
            case 5:
                NotificationPanelViewController notificationPanelViewController5 = this.f$0;
                CentralSurfaces centralSurfaces = notificationPanelViewController5.mCentralSurfaces;
                if (centralSurfaces != null && (separateNotificationAndQS = centralSurfaces.getSeparateNotificationAndQS()) != null && separateNotificationAndQS.enableSeparateNotificationAndQS()) {
                    separateNotificationAndQS.stopHorizontalSlideSwitchOnCollapse(PanelType.NOTIFICATION_PANEL);
                }
                notificationPanelViewController5.collapse(false, 1.0f, "onMiddleClicked");
                break;
            case 6:
                this.f$0.setListening(false);
                break;
            case 7:
                NotificationPanelView notificationPanelView = this.f$0.mView;
                if (notificationPanelView != null && notificationPanelView.getParent() != null) {
                    notificationPanelView.getParent().invalidateChild(notificationPanelView, NotificationPanelViewController.M_DUMMY_DIRTY_RECT);
                    break;
                }
                break;
            case 8:
                this.f$0.mIsBrightnessMirrorShowing.setValue(Boolean.FALSE);
                break;
            default:
                this.f$0.mNotificationShadeWindowController.setForceWindowCollapsed(false);
                break;
        }
    }
}
