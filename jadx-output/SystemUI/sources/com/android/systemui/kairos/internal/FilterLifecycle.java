package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.FilterLifecycleState;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FilterLifecycle implements EventsImpl {
    private FilterLifecycleState lifecycleState;
    private final NameData nameData;

    public FilterLifecycle(NameData nameData, FilterLifecycleState filterLifecycleState) {
        this.nameData = nameData;
        this.lifecycleState = filterLifecycleState;
        TaggingKt.forceInit(nameData);
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        FilterLifecycleState filterLifecycleState = this.lifecycleState;
        if (filterLifecycleState instanceof FilterLifecycleState.Dead) {
            return null;
        }
        if (filterLifecycleState instanceof FilterLifecycleState.Active) {
            FilterLifecycleState.Active active = (FilterLifecycleState.Active) filterLifecycleState;
            active.getNode().addDownstream(schedulable);
            return new ActivationResult(new NodeConnection(active.getNode(), active.getNode()), evalScope.getEpoch() == active.getNode().epoch);
        }
        if (!(filterLifecycleState instanceof FilterLifecycleState.Inactive)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        FilterNode filterNodeActivate = ((FilterLifecycleState.Inactive) filterLifecycleState).getSpec().activate(evalScope, this);
        this.lifecycleState = filterNodeActivate == null ? FilterLifecycleState.Dead.INSTANCE : new FilterLifecycleState.Active(filterNodeActivate);
        if (filterNodeActivate == null) {
            return null;
        }
        filterNodeActivate.addDownstream(schedulable);
        return new ActivationResult(new NodeConnection(filterNodeActivate, filterNodeActivate), evalScope.getEpoch() == filterNodeActivate.epoch);
    }

    public final FilterLifecycleState getLifecycleState() {
        return this.lifecycleState;
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    public final void setLifecycleState(FilterLifecycleState filterLifecycleState) {
        this.lifecycleState = filterLifecycleState;
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }
}
