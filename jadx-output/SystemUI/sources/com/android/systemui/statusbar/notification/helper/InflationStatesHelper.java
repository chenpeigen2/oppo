package com.android.systemui.statusbar.notification.helper;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class InflationStatesHelper {
    private final Map<NotificationEntry, Integer> mInflationStates = new HashMap();

    public Integer getEntryInflationState(NotificationEntry notificationEntry) {
        return -1;
    }

    public void putEntryInflationState(NotificationEntry notificationEntry, int i) {
    }

    public void removeEntryInflationState(NotificationEntry notificationEntry) {
    }
}
