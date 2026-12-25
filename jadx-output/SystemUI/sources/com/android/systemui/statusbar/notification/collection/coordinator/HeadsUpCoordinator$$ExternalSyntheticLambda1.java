package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class HeadsUpCoordinator$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ HeadsUpCoordinator f$0;
    public /* synthetic */ List f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List<PipelineEntry> list = this.f$1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (PipelineEntry pipelineEntry : list) {
            if (pipelineEntry instanceof BundleEntry) {
                linkedHashMap.put(pipelineEntry.getKey(), GroupLocation.Bundle);
            } else {
                if (!(pipelineEntry instanceof ListEntry)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                ListEntry listEntry = (ListEntry) pipelineEntry;
                if (listEntry instanceof GroupEntry) {
                    GroupEntry groupEntry = (GroupEntry) listEntry;
                    NotificationEntry summary = groupEntry.getSummary();
                    if (summary != null) {
                        linkedHashMap.put(summary.getKey(), GroupLocation.Summary);
                    }
                    Iterator<T> it = groupEntry.getChildren().iterator();
                    while (it.hasNext()) {
                        linkedHashMap.put(((NotificationEntry) it.next()).getKey(), GroupLocation.Child);
                    }
                } else {
                    if (!(listEntry instanceof NotificationEntry)) {
                        JobSupport$$ExternalSyntheticBUOutline0.m(listEntry, "unhandled type ");
                        return null;
                    }
                    linkedHashMap.put(listEntry.getKey(), GroupLocation.Isolated);
                }
            }
        }
        return linkedHashMap;
    }
}
