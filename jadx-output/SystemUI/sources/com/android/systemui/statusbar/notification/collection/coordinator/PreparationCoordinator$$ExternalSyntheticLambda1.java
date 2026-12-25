package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeTransformGroupsListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class PreparationCoordinator$$ExternalSyntheticLambda1 implements OnBeforeTransformGroupsListener {
    public /* synthetic */ PreparationCoordinator f$0;

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeTransformGroupsListener
    public final void onBeforeTransformGroups(List list) {
        PreparationCoordinator preparationCoordinator = this.f$0;
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
            if (listEntryAsListEntry != null) {
                String str = PreparationCoordinator.getPackage(listEntryAsListEntry);
                if (str != null) {
                    hashSet.add(str);
                }
            } else if (pipelineEntry instanceof BundleEntry) {
                Iterator<ListEntry> it2 = ((BundleEntry) pipelineEntry).getChildren().iterator();
                while (it2.hasNext()) {
                    String str2 = PreparationCoordinator.getPackage(it2.next());
                    if (str2 != null) {
                        hashSet.add(str2);
                    }
                }
            }
        }
        preparationCoordinator.mAppIconProvider.purgeCache(hashSet);
        preparationCoordinator.mNotificationIconStyleProvider.purgeCache(hashSet);
    }
}
