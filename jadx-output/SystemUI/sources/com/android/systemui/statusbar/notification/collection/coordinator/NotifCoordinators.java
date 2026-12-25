package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.PipelineDumpable;
import com.android.systemui.statusbar.notification.collection.PipelineDumper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotifCoordinators extends Coordinator, PipelineDumpable {
    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    /* synthetic */ void dumpPipeline(PipelineDumper pipelineDumper);
}
