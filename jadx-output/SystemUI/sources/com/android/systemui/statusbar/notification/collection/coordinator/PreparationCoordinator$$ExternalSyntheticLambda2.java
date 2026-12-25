package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class PreparationCoordinator$$ExternalSyntheticLambda2 implements OnBeforeFinalizeFilterListener {
    public /* synthetic */ PreparationCoordinator f$0;

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener
    public final void onBeforeFinalizeFilter(List list) {
        PreparationCoordinator preparationCoordinator = this.f$0;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            PipelineEntry pipelineEntry = (PipelineEntry) list.get(i2);
            if (pipelineEntry instanceof BundleEntry) {
                BundleEntry bundleEntry = (BundleEntry) pipelineEntry;
                for (ListEntry listEntry : bundleEntry.getChildren()) {
                    PreparationCoordinator$$ExternalSyntheticLambda3 preparationCoordinator$$ExternalSyntheticLambda3 = new PreparationCoordinator$$ExternalSyntheticLambda3(i);
                    preparationCoordinator$$ExternalSyntheticLambda3.f$0 = bundleEntry;
                    VarHandle.storeStoreFence();
                    BundleCoordinator.debugBundleLog("PreparationCoordinator", preparationCoordinator$$ExternalSyntheticLambda3);
                    if (listEntry instanceof GroupEntry) {
                        GroupEntry groupEntry = (GroupEntry) listEntry;
                        PreparationCoordinator$$ExternalSyntheticLambda3 preparationCoordinator$$ExternalSyntheticLambda32 = new PreparationCoordinator$$ExternalSyntheticLambda3(1);
                        preparationCoordinator$$ExternalSyntheticLambda32.f$0 = groupEntry;
                        VarHandle.storeStoreFence();
                        BundleCoordinator.debugBundleLog("PreparationCoordinator", preparationCoordinator$$ExternalSyntheticLambda32);
                        preparationCoordinator.inflateRequiredGroupViews(groupEntry);
                    } else {
                        NotificationEntry notificationEntry = (NotificationEntry) listEntry;
                        PreparationCoordinator$$ExternalSyntheticLambda3 preparationCoordinator$$ExternalSyntheticLambda33 = new PreparationCoordinator$$ExternalSyntheticLambda3(2);
                        preparationCoordinator$$ExternalSyntheticLambda33.f$0 = notificationEntry;
                        VarHandle.storeStoreFence();
                        BundleCoordinator.debugBundleLog("PreparationCoordinator", preparationCoordinator$$ExternalSyntheticLambda33);
                        preparationCoordinator.inflateRequiredNotifViews(notificationEntry);
                    }
                }
            } else if (pipelineEntry instanceof GroupEntry) {
                preparationCoordinator.inflateRequiredGroupViews((GroupEntry) pipelineEntry);
            } else {
                preparationCoordinator.inflateRequiredNotifViews((NotificationEntry) pipelineEntry);
            }
        }
    }
}
