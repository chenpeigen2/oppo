package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.view.View;
import com.android.systemui.notification.NotificationEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NotificationContentViewExt implements NotificationEx {
    private final Context context;

    public NotificationContentViewExt(Context context) {
        this.context = context;
    }

    public void bindView(NotificationContentView notificationContentView) {
    }

    public boolean isExpandable(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        return false;
    }

    public void setRemoteInputVisibleWhenApply(boolean z) {
    }

    public void setWillLaunchActivity(boolean z) {
    }

    public boolean shouldPreferContractedWhenHeightEqualsExpanded(ExpandableNotificationRow expandableNotificationRow, View view, View view2, boolean z) {
        return false;
    }

    public boolean skipQuickJudgeExpandedWhenHeadsup(boolean z, boolean z2, View view, boolean z3) {
        return false;
    }

    public void updateActionsButtonVisible(boolean z, View view) {
    }

    public void updateClipping$1() {
    }

    public void updateExpandButtons(boolean z, boolean z2) {
    }

    public void updateTitlePaddingWhenMeasure(View view) {
    }

    public boolean useExpandedForMinHeight(View view, View view2, ExpandableNotificationRow expandableNotificationRow) {
        return false;
    }

    public boolean useHeadsUpForMinHeight(View view, ExpandableNotificationRow expandableNotificationRow) {
        return false;
    }
}
