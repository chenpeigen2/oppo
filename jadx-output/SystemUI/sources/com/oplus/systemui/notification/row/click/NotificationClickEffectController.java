package com.oplus.systemui.notification.row.click;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationClickEffectController {
    private ExpandableNotificationRow effectingRow;

    public final ExpandableNotificationRow getEffectingRow() {
        return this.effectingRow;
    }

    public final void setEffectingRow(ExpandableNotificationRow expandableNotificationRow) {
        this.effectingRow = expandableNotificationRow;
    }

    public void startClickAnimation(ExpandableNotificationRow expandableNotificationRow, boolean z, boolean z2, String str, Runnable runnable) {
    }
}
