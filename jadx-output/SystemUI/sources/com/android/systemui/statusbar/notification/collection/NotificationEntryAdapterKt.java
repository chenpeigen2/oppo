package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class NotificationEntryAdapterKt {
    private static final String TAG = "NotifEntryAdapter";

    public static final boolean access$isDebugBundled(NotificationEntry notificationEntry) {
        String debugBundleAppName = BundleCoordinator.Companion.getDebugBundleAppName();
        if (debugBundleAppName == null || debugBundleAppName.length() == 0) {
            return false;
        }
        for (PipelineEntry parent = notificationEntry.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof BundleEntry) {
                return true;
            }
        }
        return false;
    }
}
