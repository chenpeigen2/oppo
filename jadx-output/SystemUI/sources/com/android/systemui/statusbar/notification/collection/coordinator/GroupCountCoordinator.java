package com.android.systemui.statusbar.notification.collection.coordinator;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.ArrayMap;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderGroupListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener;
import com.android.systemui.statusbar.notification.collection.render.NotifGroupController;
import com.oplus.systemui.statusbar.notification.collection.OplusGroupEntryExImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GroupCountCoordinator implements Coordinator {
    private final ArrayMap<GroupEntry, Integer> untruncatedChildCounts = new ArrayMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.GroupCountCoordinator$attach$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final /* synthetic */ class AnonymousClass1 implements OnBeforeFinalizeFilterListener {
        public /* synthetic */ GroupCountCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener
        public final void onBeforeFinalizeFilter(List list) {
            GroupCountCoordinator.access$onBeforeFinalizeFilter(this.$tmp0, list);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.GroupCountCoordinator$attach$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final /* synthetic */ class AnonymousClass2 implements OnAfterRenderGroupListener {
        public /* synthetic */ GroupCountCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderGroupListener
        public final void onAfterRenderGroup(GroupEntry groupEntry, NotifGroupController notifGroupController) {
            GroupCountCoordinator.access$onAfterRenderGroup(this.$tmp0, groupEntry, notifGroupController);
        }
    }

    public static final void access$onAfterRenderGroup(GroupCountCoordinator groupCountCoordinator, GroupEntry groupEntry, NotifGroupController notifGroupController) {
        Integer num = groupCountCoordinator.untruncatedChildCounts.get(groupEntry);
        if (num != null) {
            notifGroupController.setUntruncatedChildCount(num.intValue());
        } else {
            Path$$ExternalSyntheticBUOutline0.m((Object) FileProvider$$ExternalSyntheticOutline0.m("No untruncated child count for group: ", groupEntry.getKey()));
        }
    }

    public static final void access$onBeforeFinalizeFilter(GroupCountCoordinator groupCountCoordinator, List list) {
        groupCountCoordinator.untruncatedChildCounts.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            if (pipelineEntry instanceof GroupEntry) {
                GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                int size = (groupEntry.getChildren().size() - ((OplusGroupEntryExImpl) groupEntry.mGroupEntryEx).keyguardFilterOutCount()) - ((OplusGroupEntryExImpl) groupEntry.mGroupEntryEx).oplusMediaCoordinatorFilterOutCount();
                groupCountCoordinator.untruncatedChildCounts.put(groupEntry, Integer.valueOf(size));
                groupEntry.setUntruncatedChildCount(size);
            } else if (pipelineEntry instanceof BundleEntry) {
                for (ListEntry listEntry : ((BundleEntry) pipelineEntry).getChildren()) {
                    if (listEntry instanceof GroupEntry) {
                        GroupEntry groupEntry2 = (GroupEntry) listEntry;
                        int size2 = (groupEntry2.getChildren().size() - ((OplusGroupEntryExImpl) groupEntry2.mGroupEntryEx).keyguardFilterOutCount()) - ((OplusGroupEntryExImpl) groupEntry2.mGroupEntryEx).oplusMediaCoordinatorFilterOutCount();
                        groupCountCoordinator.untruncatedChildCounts.put(groupEntry2, Integer.valueOf(size2));
                        groupEntry2.setUntruncatedChildCount(size2);
                    }
                }
            }
        }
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
    }
}
