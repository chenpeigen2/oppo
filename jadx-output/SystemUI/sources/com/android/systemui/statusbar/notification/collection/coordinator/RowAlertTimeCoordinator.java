package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.ArrayMap;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderEntryListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener;
import com.android.systemui.statusbar.notification.collection.render.NotifRowController;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RowAlertTimeCoordinator implements Coordinator {
    private final ArrayMap<NotificationEntry, Long> latestAlertTimeBySummary = new ArrayMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RowAlertTimeCoordinator$attach$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final /* synthetic */ class AnonymousClass1 implements OnBeforeFinalizeFilterListener {
        public /* synthetic */ RowAlertTimeCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener
        public final void onBeforeFinalizeFilter(List list) {
            RowAlertTimeCoordinator.access$onBeforeFinalizeFilterListener(this.$tmp0, list);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RowAlertTimeCoordinator$attach$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final /* synthetic */ class AnonymousClass2 implements OnAfterRenderEntryListener {
        public /* synthetic */ RowAlertTimeCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderEntryListener
        public final void onAfterRenderEntry(NotificationEntry notificationEntry, NotifRowController notifRowController) {
            RowAlertTimeCoordinator.access$onAfterRenderEntry(this.$tmp0, notificationEntry, notifRowController);
        }
    }

    public static final void access$onAfterRenderEntry(RowAlertTimeCoordinator rowAlertTimeCoordinator, NotificationEntry notificationEntry, NotifRowController notifRowController) {
        Long l = rowAlertTimeCoordinator.latestAlertTimeBySummary.get(notificationEntry);
        notifRowController.setLastAudibleMs(l != null ? l.longValue() : notificationEntry.getLastAudiblyAlertedMs());
    }

    public static final void access$onBeforeFinalizeFilterListener(RowAlertTimeCoordinator rowAlertTimeCoordinator, List list) {
        rowAlertTimeCoordinator.latestAlertTimeBySummary.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            if (pipelineEntry instanceof GroupEntry) {
                GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                NotificationEntry summary = groupEntry.getSummary();
                if (summary == null) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                    return;
                }
                rowAlertTimeCoordinator.latestAlertTimeBySummary.put(summary, Long.valueOf(calculateLatestAlertTime(groupEntry)));
            } else if (pipelineEntry instanceof BundleEntry) {
                for (ListEntry listEntry : ((BundleEntry) pipelineEntry).getChildren()) {
                    if (listEntry instanceof GroupEntry) {
                        GroupEntry groupEntry2 = (GroupEntry) listEntry;
                        NotificationEntry summary2 = groupEntry2.getSummary();
                        if (summary2 == null) {
                            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                            return;
                        }
                        rowAlertTimeCoordinator.latestAlertTimeBySummary.put(summary2, Long.valueOf(calculateLatestAlertTime(groupEntry2)));
                    }
                }
            } else {
                continue;
            }
        }
    }

    public static long calculateLatestAlertTime(GroupEntry groupEntry) {
        Long l;
        Iterator<T> it = groupEntry.getChildren().iterator();
        if (it.hasNext()) {
            Long lValueOf = Long.valueOf(((NotificationEntry) it.next()).getLastAudiblyAlertedMs());
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((NotificationEntry) it.next()).getLastAudiblyAlertedMs());
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
            l = lValueOf;
        } else {
            l = null;
        }
        long jLongValue = l != null ? l.longValue() : 0L;
        NotificationEntry summary = groupEntry.getSummary();
        if (summary != null) {
            return Math.max(jLongValue, summary.getLastAudiblyAlertedMs());
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
        return 0L;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeFinalizeFilterListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnAfterRenderEntryListener(anonymousClass2);
    }
}
