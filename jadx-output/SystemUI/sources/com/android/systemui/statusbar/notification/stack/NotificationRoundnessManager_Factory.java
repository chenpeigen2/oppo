package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.dump.DumpManager;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NotificationRoundnessManager_Factory implements Factory {
    public static NotificationRoundnessManager newInstance(DumpManager dumpManager, NotificationRoundnessManagerExt notificationRoundnessManagerExt) {
        return new NotificationRoundnessManager(dumpManager, notificationRoundnessManagerExt);
    }
}
