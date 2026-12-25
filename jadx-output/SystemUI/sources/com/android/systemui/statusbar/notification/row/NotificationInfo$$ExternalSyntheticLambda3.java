package com.android.systemui.statusbar.notification.row;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationInfo$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationInfo f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        NotificationInfo notificationInfo = this.f$0;
        switch (i) {
            case 0:
                notificationInfo.mChosenImportance = 3;
                notificationInfo.applyAlertingBehavior(0, true);
                break;
            case 1:
                notificationInfo.mChosenImportance = 2;
                notificationInfo.applyAlertingBehavior(1, true);
                break;
            default:
                notificationInfo.mPressedApply = true;
                notificationInfo.mGutsContainer.closeControls(view, true);
                break;
        }
    }
}
