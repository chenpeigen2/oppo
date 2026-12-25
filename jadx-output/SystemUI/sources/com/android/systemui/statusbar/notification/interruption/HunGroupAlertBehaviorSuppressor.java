package com.android.systemui.statusbar.notification.interruption;

import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.ArrayList;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class HunGroupAlertBehaviorSuppressor extends VisualInterruptionFilter {
    private final Function0 notifPipelineProvider;

    public HunGroupAlertBehaviorSuppressor(Function0 function0) {
        super(SetsKt__SetsKt.setOf((Object[]) new VisualInterruptionType[]{VisualInterruptionType.PEEK, VisualInterruptionType.PULSE}), "suppressive group alert behavior");
        this.notifPipelineProvider = function0;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
    public boolean shouldSuppress(NotificationEntry notificationEntry) {
        StatusBarNotification sbn = notificationEntry.getSbn();
        if (!sbn.isGroup() || !sbn.getNotification().isGroupSummary()) {
            return false;
        }
        String groupKey = sbn.getGroupKey();
        Iterable iterable = (Iterable) this.notifPipelineProvider.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            NotificationEntry notificationEntry2 = (NotificationEntry) obj;
            if (Intrinsics.areEqual(notificationEntry2.getSbn().getGroupKey(), groupKey) && !notificationEntry2.getSbn().getNotification().isGroupSummary() && !Intrinsics.areEqual(notificationEntry2.getKey(), notificationEntry.getKey())) {
                arrayList.add(obj);
            }
        }
        return arrayList.size() > 1 || notificationEntry.getSbn().getNotification().suppressAlertingDueToGrouping();
    }
}
