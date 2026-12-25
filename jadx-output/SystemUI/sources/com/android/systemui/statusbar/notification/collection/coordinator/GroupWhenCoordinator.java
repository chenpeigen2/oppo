package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.ArrayMap;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderGroupListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener;
import com.android.systemui.statusbar.notification.collection.render.NotifGroupController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GroupWhenCoordinator implements Coordinator {
    private Runnable cancelInvalidateListRunnable;
    private final DelayableExecutor delayableExecutor;
    private final Runnable invalidateListRunnable;
    private final GroupWhenCoordinator$invalidator$1 invalidator = new GroupWhenCoordinator$invalidator$1("GroupWhenCoordinator");
    private final ArrayMap<GroupEntry, Long> notificationGroupTimes = new ArrayMap<>();
    private final SystemClock systemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.GroupWhenCoordinator$attach$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 implements OnBeforeFinalizeFilterListener {
        public /* synthetic */ GroupWhenCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener
        public final void onBeforeFinalizeFilter(List list) {
            GroupWhenCoordinator.access$onBeforeFinalizeFilterListener(this.$tmp0, list);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.GroupWhenCoordinator$attach$2, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass2 implements OnAfterRenderGroupListener {
        public /* synthetic */ GroupWhenCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderGroupListener
        public final void onAfterRenderGroup(GroupEntry groupEntry, NotifGroupController notifGroupController) {
            GroupWhenCoordinator.access$onAfterRenderGroupListener(this.$tmp0, groupEntry, notifGroupController);
        }
    }

    public GroupWhenCoordinator(DelayableExecutor delayableExecutor, SystemClock systemClock) {
        this.delayableExecutor = delayableExecutor;
        this.systemClock = systemClock;
        GroupWhenCoordinator$invalidateListRunnable$1 groupWhenCoordinator$invalidateListRunnable$1 = new GroupWhenCoordinator$invalidateListRunnable$1();
        groupWhenCoordinator$invalidateListRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.invalidateListRunnable = groupWhenCoordinator$invalidateListRunnable$1;
    }

    public static final void access$onAfterRenderGroupListener(GroupWhenCoordinator groupWhenCoordinator, GroupEntry groupEntry, NotifGroupController notifGroupController) {
        Long l = groupWhenCoordinator.notificationGroupTimes.get(groupEntry);
        if (l != null) {
            notifGroupController.setNotificationGroupWhen(l.longValue());
        }
    }

    public static final void access$onBeforeFinalizeFilterListener(GroupWhenCoordinator groupWhenCoordinator, List list) {
        Runnable runnable = groupWhenCoordinator.cancelInvalidateListRunnable;
        if (runnable != null) {
            runnable.run();
        }
        groupWhenCoordinator.cancelInvalidateListRunnable = null;
        groupWhenCoordinator.notificationGroupTimes.clear();
        ((SystemClockImpl) groupWhenCoordinator.systemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = list.iterator();
        long jMin = Long.MAX_VALUE;
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            if (pipelineEntry instanceof GroupEntry) {
                GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                long jCalculateGroupNotificationTime = calculateGroupNotificationTime(groupEntry, jCurrentTimeMillis);
                groupWhenCoordinator.notificationGroupTimes.put(groupEntry, Long.valueOf(jCalculateGroupNotificationTime));
                if (jCalculateGroupNotificationTime > jCurrentTimeMillis) {
                    jMin = Math.min(jMin, jCalculateGroupNotificationTime);
                }
            } else if (pipelineEntry instanceof BundleEntry) {
                for (ListEntry listEntry : ((BundleEntry) pipelineEntry).getChildren()) {
                    if (listEntry instanceof GroupEntry) {
                        GroupEntry groupEntry2 = (GroupEntry) listEntry;
                        long jCalculateGroupNotificationTime2 = calculateGroupNotificationTime(groupEntry2, jCurrentTimeMillis);
                        groupWhenCoordinator.notificationGroupTimes.put(groupEntry2, Long.valueOf(jCalculateGroupNotificationTime2));
                        if (jCalculateGroupNotificationTime2 > jCurrentTimeMillis) {
                            jMin = Math.min(jMin, jCalculateGroupNotificationTime2);
                        }
                    }
                }
            }
        }
        if (jMin != Long.MAX_VALUE) {
            groupWhenCoordinator.cancelInvalidateListRunnable = groupWhenCoordinator.delayableExecutor.executeDelayed(groupWhenCoordinator.invalidateListRunnable, jMin - jCurrentTimeMillis);
        }
    }

    public static long calculateGroupNotificationTime(GroupEntry groupEntry, long j) {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isExpRegion()) {
            return groupEntry.mGroupEntryEx.getUpdateTime();
        }
        Iterator<Object> it = SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(groupEntry.getChildren()), new GroupWhenCoordinator$$ExternalSyntheticLambda0()).iterator();
        long jMax = Long.MIN_VALUE;
        long jMin = Long.MAX_VALUE;
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (j - jLongValue > 0) {
                jMax = Math.max(jMax, jLongValue);
            } else {
                jMin = Math.min(jMin, jLongValue);
            }
        }
        if (jMax != Long.MIN_VALUE || jMin != Long.MAX_VALUE) {
            return jMin != Long.MAX_VALUE ? jMin : jMax;
        }
        NotificationEntry summary = groupEntry.getSummary();
        if (summary != null) {
            return summary.getCreationTime();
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
        notifPipeline.addOnAfterRenderGroupListener(anonymousClass2);
        notifPipeline.addPreRenderInvalidator(this.invalidator);
    }
}
