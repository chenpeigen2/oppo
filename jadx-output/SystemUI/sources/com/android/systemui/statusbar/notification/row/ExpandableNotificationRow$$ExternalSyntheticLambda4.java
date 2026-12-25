package com.android.systemui.statusbar.notification.row;

import android.view.View;
import android.view.ViewStub;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ExpandableNotificationRow$$ExternalSyntheticLambda4 implements ViewStub.OnInflateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableNotificationRow f$0;

    public /* synthetic */ ExpandableNotificationRow$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        int i = this.$r8$classId;
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        switch (i) {
            case 0:
                SourceType sourceType = ExpandableNotificationRow.BASE_VALUE;
                NotificationGuts notificationGuts = (NotificationGuts) view;
                expandableNotificationRow.mGuts = notificationGuts;
                notificationGuts.setClipTopAmount(expandableNotificationRow.getClipTopAmount());
                expandableNotificationRow.mGuts.setClipBottomAmount(expandableNotificationRow.getClipBottomAmount());
                expandableNotificationRow.mGuts.setTopOverlap(expandableNotificationRow.mTopOverlap);
                expandableNotificationRow.mGuts.setBottomOverlap(expandableNotificationRow.mBottomOverlap);
                expandableNotificationRow.mGuts.setActualHeight(expandableNotificationRow.getActualHeight());
                expandableNotificationRow.mGutsStub = null;
                break;
            default:
                SourceType sourceType2 = ExpandableNotificationRow.BASE_VALUE;
                NotificationChildrenContainer notificationChildrenContainer = (NotificationChildrenContainer) view;
                expandableNotificationRow.mChildrenContainer = notificationChildrenContainer;
                notificationChildrenContainer.setHeaderClickListener(expandableNotificationRow.mExpandClickListener);
                expandableNotificationRow.mChildrenContainer.setIsMinimized(expandableNotificationRow.mIsMinimized);
                expandableNotificationRow.mChildrenContainer.setContainingNotification(expandableNotificationRow);
                expandableNotificationRow.mChildrenContainer.onNotificationUpdated();
                expandableNotificationRow.mChildrenContainer.setLogger(expandableNotificationRow.mChildrenContainerLogger);
                expandableNotificationRow.mTranslateableViews.add(expandableNotificationRow.mChildrenContainer);
                break;
        }
    }
}
