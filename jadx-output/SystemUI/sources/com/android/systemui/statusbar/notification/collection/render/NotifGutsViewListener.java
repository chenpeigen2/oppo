package com.android.systemui.statusbar.notification.collection.render;

import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.row.NotificationGuts;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotifGutsViewListener {
    void onGutsClose(EntryAdapter entryAdapter);

    void onGutsOpen(EntryAdapter entryAdapter, NotificationGuts notificationGuts);
}
