package com.android.systemui.statusbar.notification;

import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NotificationClicker$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public /* synthetic */ ExpandableNotificationRow f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f$0.getEntryAdapter().onNotificationBubbleIconClicked();
    }
}
