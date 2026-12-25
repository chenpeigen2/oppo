package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.DemuxLifecycleState;
import com.android.systemui.kairos.internal.DemuxNode;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DemuxLifecycle {
    private DemuxLifecycleState lifecycleState;
    private final NameData nameData;

    public DemuxLifecycle(NameData nameData, DemuxLifecycleState demuxLifecycleState) {
        this.nameData = nameData;
        this.lifecycleState = demuxLifecycleState;
        TaggingKt.forceInit(nameData);
    }

    public final DemuxNode.BranchNode activate(EvalScope evalScope, Object obj) {
        DemuxLifecycleState demuxLifecycleState = this.lifecycleState;
        if (demuxLifecycleState instanceof DemuxLifecycleState.Dead) {
            return null;
        }
        if (demuxLifecycleState instanceof DemuxLifecycleState.Active) {
            return ((DemuxLifecycleState.Active) demuxLifecycleState).getNode().getAndMaybeAddDownstream(evalScope, obj);
        }
        if (!(demuxLifecycleState instanceof DemuxLifecycleState.Inactive)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        DemuxNode demuxNodeActivate = ((DemuxLifecycleState.Inactive) demuxLifecycleState).getSpec().activate(evalScope, this);
        this.lifecycleState = demuxNodeActivate == null ? DemuxLifecycleState.Dead.INSTANCE : new DemuxLifecycleState.Active(demuxNodeActivate);
        if (demuxNodeActivate != null) {
            return demuxNodeActivate.getAndMaybeAddDownstream(evalScope, obj);
        }
        return null;
    }

    public final DemuxLifecycleState getLifecycleState() {
        return this.lifecycleState;
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    public final void setLifecycleState(DemuxLifecycleState demuxLifecycleState) {
        this.lifecycleState = demuxLifecycleState;
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }
}
