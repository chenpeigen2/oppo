package com.oplus.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusMediaCoordinator$mediaNotifSectioner$2$1$getComparator$1 extends NotifComparator {
    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator
    public final int compare(PipelineEntry pipelineEntry, PipelineEntry pipelineEntry2) {
        boolean z = pipelineEntry instanceof ListEntry;
        if (z && (pipelineEntry2 instanceof ListEntry)) {
            return Intrinsics.compare(((ListEntry) pipelineEntry).getCreationTime(), ((ListEntry) pipelineEntry2).getCreationTime());
        }
        if (z) {
            return 1;
        }
        return pipelineEntry2 instanceof ListEntry ? -1 : 0;
    }
}
