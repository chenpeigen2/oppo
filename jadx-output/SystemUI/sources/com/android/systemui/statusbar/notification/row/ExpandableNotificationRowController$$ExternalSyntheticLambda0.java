package com.android.systemui.statusbar.notification.row;

import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.google.android.msdl.data.model.MSDLToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ExpandableNotificationRowController$$ExternalSyntheticLambda0 implements ExpandableNotificationRow.LongPressListener {
    public /* synthetic */ ExpandableNotificationRowController f$0;

    @Override // com.android.systemui.statusbar.notification.row.ExpandableNotificationRow.LongPressListener
    public final boolean onLongPress(ExpandableNotificationRow expandableNotificationRow, int i, int i2, NotificationMenuRowPlugin.MenuItem menuItem) {
        ExpandableNotificationRowController expandableNotificationRowController = this.f$0;
        expandableNotificationRowController.mMSDLPlayer.playToken(MSDLToken.LONG_PRESS, null);
        ExpandableNotificationRow expandableNotificationRow2 = expandableNotificationRowController.mView;
        if (!expandableNotificationRow2.mIsSummaryWithChildren || expandableNotificationRow2.mIsBundle) {
            return expandableNotificationRowController.mNotificationGutsManager.openGuts(expandableNotificationRow, i, i2, menuItem);
        }
        expandableNotificationRow2.mExpandClickListener.onClick(expandableNotificationRow2);
        return true;
    }
}
