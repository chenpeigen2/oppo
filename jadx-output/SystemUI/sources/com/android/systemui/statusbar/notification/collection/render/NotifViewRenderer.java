package com.android.systemui.statusbar.notification.collection.render;

import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotifViewRenderer {
    NotifRowController getBundleController(BundleEntry bundleEntry);

    NotifGroupController getGroupController(GroupEntry groupEntry);

    NotifRowController getRowController(NotificationEntry notificationEntry);

    void onRenderList(List<? extends PipelineEntry> list, Map<PipelineEntry, NotifSection> map);
}
