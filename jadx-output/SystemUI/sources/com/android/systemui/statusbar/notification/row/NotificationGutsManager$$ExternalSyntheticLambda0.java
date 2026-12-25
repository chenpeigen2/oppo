package com.android.systemui.statusbar.notification.row;

import com.android.systemui.statusbar.notification.collection.coordinator.GutsCoordinator$mGutsListener$1;
import com.android.systemui.statusbar.notification.collection.render.NotifGutsViewListener;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationGutsManager$$ExternalSyntheticLambda0 implements NotificationGuts.OnGutsClosedListener, NotificationGuts.OnHeightChangedListener {
    public /* synthetic */ NotificationGutsManager f$0;
    public /* synthetic */ ExpandableNotificationRow f$1;

    public void onGutsClosed(NotificationGuts notificationGuts) {
        NotificationGutsManager notificationGutsManager = this.f$0;
        ExpandableNotificationRow expandableNotificationRow = this.f$1;
        expandableNotificationRow.updateContentAccessibilityImportanceForGuts(true);
        NotificationGuts.GutsContent gutsContent = notificationGuts.mGutsContent;
        if (!(gutsContent != null ? gutsContent.willBeRemoved() : false) && !expandableNotificationRow.mRemoved) {
            notificationGutsManager.mListContainer.onHeightChanged(expandableNotificationRow, true ^ ((StatusBarNotificationPresenter) notificationGutsManager.mPresenter).mPanelExpansionInteractor.isFullyCollapsed(), "NGM.bindGuts");
        }
        if (notificationGutsManager.mNotificationGutsExposed == notificationGuts) {
            notificationGutsManager.mNotificationGutsExposed = null;
        }
        NotifGutsViewListener notifGutsViewListener = notificationGutsManager.mGutsListener;
        if (notifGutsViewListener != null) {
            ((GutsCoordinator$mGutsListener$1) notifGutsViewListener).onGutsClose(expandableNotificationRow.getEntryAdapter());
            expandableNotificationRow.updateBubbleButton();
        }
        expandableNotificationRow.getEntryAdapter().setInlineControlsShown(false);
    }
}
