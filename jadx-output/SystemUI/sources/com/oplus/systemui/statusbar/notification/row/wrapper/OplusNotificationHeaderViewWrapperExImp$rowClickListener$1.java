package com.oplus.systemui.statusbar.notification.row.wrapper;

import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusNotificationHeaderViewWrapperExImp$rowClickListener$1 implements View.OnClickListener {
    public /* synthetic */ OplusNotificationHeaderViewWrapperExImp this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ExpandableNotificationRow expandableNotificationRow;
        View.OnClickListener clickerListener;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) this.this$0.getBase();
        if (notificationHeaderViewWrapper == null || (expandableNotificationRow = notificationHeaderViewWrapper.mRow) == null || (clickerListener = expandableNotificationRow.getClickerListener()) == null) {
            return;
        }
        clickerListener.onClick(expandableNotificationRow);
    }
}
