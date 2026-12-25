package com.android.systemui.statusbar.notification.row;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationConversationInfo$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationConversationInfo f$0;

    public /* synthetic */ NotificationConversationInfo$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        NotificationConversationInfo notificationConversationInfo = this.f$0;
        switch (i) {
            case 0:
                int i2 = NotificationConversationInfo.$r8$clinit;
                notificationConversationInfo.setSelectedAction(2);
                notificationConversationInfo.updateToggleActions(notificationConversationInfo.mSelectedAction, true);
                break;
            case 1:
                int i3 = NotificationConversationInfo.$r8$clinit;
                notificationConversationInfo.setSelectedAction(0);
                notificationConversationInfo.updateToggleActions(notificationConversationInfo.mSelectedAction, true);
                break;
            case 2:
                int i4 = NotificationConversationInfo.$r8$clinit;
                notificationConversationInfo.setSelectedAction(4);
                notificationConversationInfo.updateToggleActions(notificationConversationInfo.mSelectedAction, true);
                break;
            default:
                NotificationConversationInfo.m6753$r8$lambda$a0BkpDYM8drUHqbRaBoTyos9t0(notificationConversationInfo, view);
                break;
        }
    }
}
