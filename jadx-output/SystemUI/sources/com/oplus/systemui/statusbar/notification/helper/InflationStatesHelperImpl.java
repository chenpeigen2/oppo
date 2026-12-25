package com.oplus.systemui.statusbar.notification.helper;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.helper.InflationStatesHelper;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class InflationStatesHelperImpl extends InflationStatesHelper {
    private final Map<NotificationEntry, Integer> mInflationStates = new HashMap();

    @Override // com.android.systemui.statusbar.notification.helper.InflationStatesHelper
    public Integer getEntryInflationState(NotificationEntry notificationEntry) {
        return this.mInflationStates.get(notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.helper.InflationStatesHelper
    public void putEntryInflationState(NotificationEntry notificationEntry, int i) {
        this.mInflationStates.put(notificationEntry, Integer.valueOf(i));
    }

    @Override // com.android.systemui.statusbar.notification.helper.InflationStatesHelper
    public void removeEntryInflationState(NotificationEntry notificationEntry) {
        this.mInflationStates.remove(notificationEntry);
    }
}
