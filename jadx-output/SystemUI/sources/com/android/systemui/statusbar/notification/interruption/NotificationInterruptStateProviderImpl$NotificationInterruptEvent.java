package com.android.systemui.statusbar.notification.interruption;

import com.android.internal.logging.UiEventLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public enum NotificationInterruptStateProviderImpl$NotificationInterruptEvent implements UiEventLogger.UiEventEnum {
    FSI_SUPPRESSED_SUPPRESSIVE_GROUP_ALERT_BEHAVIOR(1235),
    FSI_SUPPRESSED_SUPPRESSIVE_BUBBLE_METADATA(1353),
    FSI_SUPPRESSED_NO_HUN_OR_KEYGUARD(1236),
    HUN_SUPPRESSED_OLD_WHEN(1237),
    /* JADX INFO: Fake field, exist only in values array */
    HUN_SNOOZE_BYPASSED_POTENTIALLY_SUPPRESSED_FSI(1269);

    private final int mId;

    NotificationInterruptStateProviderImpl$NotificationInterruptEvent(int i) {
        this.mId = i;
    }

    public int getId() {
        return this.mId;
    }
}
