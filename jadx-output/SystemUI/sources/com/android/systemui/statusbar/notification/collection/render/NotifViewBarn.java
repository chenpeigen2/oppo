package com.android.systemui.statusbar.notification.collection.render;

import androidx.room.BaseRoomConnectionManager$$ExternalSyntheticBUOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotifViewBarn {
    private final Map<String, NotifViewController> rowMap = new LinkedHashMap();

    public final void registerViewForEntry(PipelineEntry pipelineEntry, NotifViewController notifViewController) {
        this.rowMap.put(pipelineEntry.getKey(), notifViewController);
    }

    public final void removeViewForEntry(PipelineEntry pipelineEntry) {
        this.rowMap.remove(pipelineEntry.getKey());
    }

    public final NotifGroupController requireGroupController(NotificationEntry notificationEntry) {
        NotifViewController notifViewController = this.rowMap.get(notificationEntry.getKey());
        if (notifViewController != null) {
            return notifViewController;
        }
        BaseRoomConnectionManager$$ExternalSyntheticBUOutline0.m(notificationEntry.getKey(), "No view has been registered for entry: ");
        return null;
    }

    public final NodeController requireNodeController(PipelineEntry pipelineEntry) {
        NotifViewController notifViewController = this.rowMap.get(pipelineEntry.getKey());
        if (notifViewController != null) {
            return notifViewController;
        }
        BaseRoomConnectionManager$$ExternalSyntheticBUOutline0.m(pipelineEntry.getKey(), "No view has been registered for entry: ");
        return null;
    }

    public final NotifRowController requireRowController(NotificationEntry notificationEntry) {
        NotifViewController notifViewController = this.rowMap.get(notificationEntry.getKey());
        if (notifViewController != null) {
            return notifViewController;
        }
        BaseRoomConnectionManager$$ExternalSyntheticBUOutline0.m(notificationEntry.getKey(), "No view has been registered for entry: ");
        return null;
    }
}
