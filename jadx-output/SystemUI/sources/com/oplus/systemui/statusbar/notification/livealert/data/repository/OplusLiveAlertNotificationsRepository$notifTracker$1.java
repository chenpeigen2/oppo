package com.oplus.systemui.statusbar.notification.livealert.data.repository;

import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusLiveAlertNotificationsRepository$notifTracker$1 implements OnBeforeRenderListListener {
    public /* synthetic */ OplusLiveAlertNotificationsRepository this$0;

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
    public final void onBeforeRenderList(List list) {
        OplusLiveAlertNotificationsRepository oplusLiveAlertNotificationsRepository = this.this$0;
        oplusLiveAlertNotificationsRepository.entries = list;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            if (pipelineEntry instanceof NotificationEntry) {
                OplusLiveAlertNotificationsRepository.access$processNotificationEntry(oplusLiveAlertNotificationsRepository, (NotificationEntry) pipelineEntry);
            } else if (pipelineEntry instanceof GroupEntry) {
                for (NotificationEntry notificationEntry : ((GroupEntry) pipelineEntry).getChildren()) {
                    notificationEntry.getClass();
                    OplusLiveAlertNotificationsRepository.access$processNotificationEntry(oplusLiveAlertNotificationsRepository, notificationEntry);
                }
            }
        }
    }
}
