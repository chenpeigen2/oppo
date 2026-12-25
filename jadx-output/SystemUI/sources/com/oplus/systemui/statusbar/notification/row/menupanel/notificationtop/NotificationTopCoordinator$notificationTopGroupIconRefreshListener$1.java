package com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop;

import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderListListener;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt___SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationTopCoordinator$notificationTopGroupIconRefreshListener$1 implements OnAfterRenderListListener {
    public /* synthetic */ NotificationTopCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderListListener
    public final void onAfterRenderList(List list) {
        NotificationEntry summary;
        ExpandableNotificationRow row;
        NotificationTopCoordinator notificationTopCoordinator = this.this$0;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            GroupEntry groupEntry = pipelineEntry instanceof GroupEntry ? (GroupEntry) pipelineEntry : null;
            if (groupEntry != null && (summary = groupEntry.getSummary()) != null && (row = summary.getRow()) != null && row.mIsSummaryWithChildren) {
                linkedHashSet.add(NotificationTopUtils.getNotificationTopKey(summary.getSbn().getPackageName(), Integer.valueOf(UserHandle.getUserId(summary.getSbn().getUid()))));
            }
        }
        Set setMinus = SetsKt___SetsKt.minus((Set) linkedHashSet, (Iterable) notificationTopCoordinator.lastGroupedKeys);
        notificationTopCoordinator.lastGroupedKeys.clear();
        notificationTopCoordinator.lastGroupedKeys.addAll(linkedHashSet);
        if (setMinus.isEmpty()) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "NotificationTopCoordinator-->".concat("refresh top icon after grouped: " + setMinus));
        }
        NotificationTopCoordinator.access$resolveNotificationTopIcon(notificationTopCoordinator, setMinus);
    }
}
