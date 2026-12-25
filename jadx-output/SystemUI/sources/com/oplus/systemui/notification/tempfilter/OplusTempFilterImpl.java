package com.oplus.systemui.notification.tempfilter;

import android.view.View;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.render.NodeController;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusTempFilterImpl extends OplusTempFilter {
    @Override // com.oplus.systemui.notification.tempfilter.OplusTempFilter
    public boolean addChildAt(NotificationListContainer notificationListContainer, NodeController nodeController, int i) {
        return false;
    }

    @Override // com.oplus.systemui.notification.tempfilter.OplusTempFilter
    public boolean removeChild(NotificationListContainer notificationListContainer, NodeController nodeController, boolean z) {
        NotificationEntry entry;
        NotifFilter excludingFilter;
        View view = nodeController.getView();
        if (!(view instanceof ExpandableNotificationRow) || (entry = ((ExpandableNotificationRow) view).getEntry()) == null || (excludingFilter = entry.getExcludingFilter()) == null) {
            return false;
        }
        excludingFilter.isTempFilterOut();
        return false;
    }
}
