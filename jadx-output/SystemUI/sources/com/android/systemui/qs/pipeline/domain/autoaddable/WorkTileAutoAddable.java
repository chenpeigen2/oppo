package com.android.systemui.qs.pipeline.domain.autoaddable;

import android.os.UserHandle;
import com.android.systemui.qs.pipeline.data.restoreprocessors.WorkTileRestoreProcessor;
import com.android.systemui.qs.pipeline.domain.model.AutoAddTracking;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WorkTileAutoAddable implements AutoAddable {
    private final UserTracker userTracker;
    private final WorkTileRestoreProcessor workTileRestoreProcessor;
    private final TileSpec spec = TileSpec.Companion.create("work");
    private final AutoAddTracking.Always autoAddTracking = AutoAddTracking.Always.INSTANCE;
    private final String description = "WorkTileAutoAddable (" + getAutoAddTracking() + ")";

    public WorkTileAutoAddable(UserTracker userTracker, WorkTileRestoreProcessor workTileRestoreProcessor) {
        this.userTracker = userTracker;
        this.workTileRestoreProcessor = workTileRestoreProcessor;
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public Flow autoAddSignal(int i) {
        Flow flowRemoveTrackingForUser = this.workTileRestoreProcessor.removeTrackingForUser(UserHandle.of(i));
        WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1 workTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1 = new WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1();
        workTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = flowRemoveTrackingForUser;
        workTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1.this$0 = this;
        workTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1.$userId$inlined = i;
        VarHandle.storeStoreFence();
        return FlowKt.merge(workTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1, FlowConflatedKt.conflatedCallbackFlow(new WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1(this, i, null)));
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public String getDescription() {
        return this.description;
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public AutoAddTracking.Always getAutoAddTracking() {
        return this.autoAddTracking;
    }
}
