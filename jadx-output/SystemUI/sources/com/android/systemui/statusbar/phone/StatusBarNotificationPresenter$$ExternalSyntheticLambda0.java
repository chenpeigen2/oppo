package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.notification.collection.render.NotifShadeEventSource;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StatusBarNotificationPresenter$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ StatusBarNotificationPresenter f$0;
    public /* synthetic */ VisualInterruptionDecisionProvider f$1;

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarNotificationPresenter statusBarNotificationPresenter = this.f$0;
        VisualInterruptionDecisionProvider visualInterruptionDecisionProvider = this.f$1;
        NotifShadeEventSource notifShadeEventSource = statusBarNotificationPresenter.mNotifShadeEventSource;
        StatusBarNotificationPresenter$$ExternalSyntheticLambda1 statusBarNotificationPresenter$$ExternalSyntheticLambda1 = new StatusBarNotificationPresenter$$ExternalSyntheticLambda1(0);
        statusBarNotificationPresenter$$ExternalSyntheticLambda1.f$0 = statusBarNotificationPresenter;
        VarHandle.storeStoreFence();
        notifShadeEventSource.setShadeEmptiedCallback(statusBarNotificationPresenter$$ExternalSyntheticLambda1);
        StatusBarNotificationPresenter$$ExternalSyntheticLambda1 statusBarNotificationPresenter$$ExternalSyntheticLambda12 = new StatusBarNotificationPresenter$$ExternalSyntheticLambda1(1);
        statusBarNotificationPresenter$$ExternalSyntheticLambda12.f$0 = statusBarNotificationPresenter;
        VarHandle.storeStoreFence();
        notifShadeEventSource.setNotifRemovedByUserCallback(statusBarNotificationPresenter$$ExternalSyntheticLambda12);
        visualInterruptionDecisionProvider.addCondition(statusBarNotificationPresenter.mAlertsDisabledCondition);
        visualInterruptionDecisionProvider.addCondition(statusBarNotificationPresenter.mVrModeCondition);
        visualInterruptionDecisionProvider.addFilter(statusBarNotificationPresenter.mNeedsRedactionFilter);
        visualInterruptionDecisionProvider.addCondition(statusBarNotificationPresenter.mPanelsDisabledCondition);
        NotificationLockscreenUserManager notificationLockscreenUserManager = statusBarNotificationPresenter.mLockscreenUserManager;
        notificationLockscreenUserManager.setUpWithPresenter(statusBarNotificationPresenter);
        NotificationGutsManager notificationGutsManager = statusBarNotificationPresenter.mGutsManager;
        NotificationListContainer notificationListContainer = statusBarNotificationPresenter.mNotifListContainer;
        StatusBarNotificationPresenter.AnonymousClass2 anonymousClass2 = statusBarNotificationPresenter.mOnSettingsClickListener;
        notificationGutsManager.mPresenter = statusBarNotificationPresenter;
        notificationGutsManager.mListContainer = notificationListContainer;
        notificationGutsManager.mOnSettingsClickListener = anonymousClass2;
        statusBarNotificationPresenter.mHeadsUpManager.setUser(notificationLockscreenUserManager.getCurrentUserId());
        statusBarNotificationPresenter.mCommandQueue.animateCollapsePanels();
        statusBarNotificationPresenter.mMediaManager.clearCurrentMediaNotification();
    }
}
