package com.android.systemui.statusbar.notification.collection.notifcollection;

import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.Collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface CommonNotifCollection {
    void addCollectionListener(NotifCollectionListener notifCollectionListener);

    Collection<BundleEntry> getAllBundles();

    Collection<NotificationEntry> getAllNotifs();

    NotificationEntry getEntry(String str);
}
