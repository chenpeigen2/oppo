package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class BundleUtil {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean isClassified(PipelineEntry pipelineEntry) {
            return (pipelineEntry instanceof NotificationEntry) && isClassified((NotificationEntry) pipelineEntry);
        }

        public final boolean isClassified(NotificationEntry notificationEntry) {
            return notificationEntry.isBundled();
        }
    }
}
