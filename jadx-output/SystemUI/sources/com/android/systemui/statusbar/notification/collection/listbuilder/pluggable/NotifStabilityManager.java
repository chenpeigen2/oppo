package com.android.systemui.statusbar.notification.collection.listbuilder.pluggable;

import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NotifStabilityManager extends Pluggable {
    public NotifStabilityManager(String str) {
        super(str);
    }

    public abstract boolean isEntryReorderingAllowed(PipelineEntry pipelineEntry);

    public abstract boolean isEveryChangeAllowed();

    public abstract boolean isGroupPruneAllowed(GroupEntry groupEntry);

    public abstract boolean isParentChangeAllowed(GroupEntry groupEntry);

    public abstract boolean isParentChangeAllowed(NotificationEntry notificationEntry);

    public abstract boolean isPipelineRunAllowed();

    public abstract boolean isSectionChangeAllowed(NotificationEntry notificationEntry);

    public abstract void onBeginRun$1();

    public abstract void onEntryReorderSuppressed();
}
