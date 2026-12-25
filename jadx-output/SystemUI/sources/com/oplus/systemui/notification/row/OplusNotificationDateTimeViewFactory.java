package com.oplus.systemui.notification.row;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.DateTimeView;
import android.widget.OplusNotificationDateTimeView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotifRemoteViewsFactory;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusNotificationDateTimeViewFactory implements NotifRemoteViewsFactory {
    @Override // com.android.systemui.statusbar.notification.row.NotifRemoteViewsFactory
    public View instantiate(ExpandableNotificationRow expandableNotificationRow, int i, View view, String str, Context context, AttributeSet attributeSet) {
        if (Intrinsics.areEqual(str, DateTimeView.class.getName()) || Intrinsics.areEqual(str, "DateTimeView") || Intrinsics.areEqual(str, OplusNotificationDateTimeView.class.getName()) || Intrinsics.areEqual(str, "OplusNotificationDateTimeView")) {
            return new com.oplus.systemui.notification.row.widget.OplusNotificationDateTimeView(context, attributeSet, 4, 0);
        }
        return null;
    }
}
