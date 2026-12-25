package com.oplus.systemui.notification.data;

import android.service.notification.StatusBarNotification;
import com.android.systemui.notification.NotificationEx;
import com.android.systemui.statusbar.notification.collection.EntryWithDismissStats;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class NotificationForceGroupEx implements NotificationEx {
    public void endGroupList() {
    }

    public String getGroupKey(StatusBarNotification statusBarNotification) {
        return statusBarNotification.getGroupKey();
    }

    public NotificationEntry getOplusAutoGroupSummary(StatusBarNotification statusBarNotification) {
        return null;
    }

    public List<EntryWithDismissStats> includeOplusAutoGroupToDismiss(List<EntryWithDismissStats> list, Collection<? extends NotificationEntry> collection, Map<String, ? extends NotificationEntry> map) {
        return list;
    }

    public void startGroupNotifs(List<? extends PipelineEntry> list) {
    }
}
