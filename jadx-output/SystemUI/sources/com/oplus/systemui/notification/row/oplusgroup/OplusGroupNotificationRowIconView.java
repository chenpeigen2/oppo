package com.oplus.systemui.notification.row.oplusgroup;

import android.content.Context;
import android.util.AttributeSet;
import com.android.internal.widget.NotificationRowIconView;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusGroupNotificationRowIconView extends NotificationRowIconView {
    public /* synthetic */ OplusGroupNotificationRowIconView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public OplusGroupNotificationRowIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public OplusGroupNotificationRowIconView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public OplusGroupNotificationRowIconView(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public OplusGroupNotificationRowIconView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
