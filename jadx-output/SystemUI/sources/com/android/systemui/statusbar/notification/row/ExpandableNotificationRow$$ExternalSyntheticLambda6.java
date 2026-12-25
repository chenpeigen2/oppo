package com.android.systemui.statusbar.notification.row;

import android.view.View;
import com.android.systemui.statusbar.notification.SourceType;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ExpandableNotificationRow$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public /* synthetic */ ExpandableNotificationRow f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        SourceType sourceType = ExpandableNotificationRow.BASE_VALUE;
        expandableNotificationRow.performDismiss(false);
    }
}
