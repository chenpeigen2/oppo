package com.android.systemui.kairos.internal;

import androidx.collection.ScatterSet;
import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.FilterLifecycleState;
import com.android.systemui.kairos.internal.Schedulable;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FilterNode implements SchedulableNode, PushNode {
    private final DownstreamSet downstreamSet;
    public long epoch;
    private final FilterLifecycle lifecycle;
    private final NameData nameData;
    private final Function2 predicate;
    private final Schedulable.N schedulable;
    private final FilterActivator spec;
    public NodeConnection upstreamConnection;

    public FilterNode(NameData nameData, FilterLifecycle filterLifecycle, FilterActivator filterActivator, Function2 function2) {
        this.nameData = nameData;
        this.lifecycle = filterLifecycle;
        this.spec = filterActivator;
        this.predicate = function2;
        TaggingKt.forceInit(nameData);
        this.schedulable = new Schedulable.N(this);
        this.downstreamSet = new DownstreamSet();
        this.epoch = Long.MIN_VALUE;
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public void addDownstream(Schedulable schedulable) {
        this.downstreamSet.add(schedulable);
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public void adjustDirectUpstream(Scheduler scheduler, int i, int i2) {
        this.downstreamSet.adjustDirectUpstream(scheduler, i, i2);
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public void adjustIndirectUpstream(Scheduler scheduler, int i, int i2, ScatterSet scatterSet, ScatterSet scatterSet2) {
        this.downstreamSet.adjustIndirectUpstream(scheduler, i, i2, scatterSet, scatterSet2);
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public void deactivateIfNeeded(EvalScope evalScope) {
        if (GraphKt.isEmpty(this.downstreamSet)) {
            this.lifecycle.setLifecycleState(new FilterLifecycleState.Inactive(this.spec));
            EventsImplKt.removeDownstreamAndDeactivateIfNeeded(getUpstreamConnection(), this.schedulable, evalScope);
        }
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public DepthTracker getDepthTracker() {
        return EventsImplKt.getDepthTracker(getUpstreamConnection());
    }

    public final FilterLifecycle getLifecycle() {
        return this.lifecycle;
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    @Override // com.android.systemui.kairos.internal.PushNode, com.android.systemui.kairos.internal.PullNode
    public Object getPushEvent(int i, EvalScope evalScope) {
        return EventsImplKt.getPushEvent(getUpstreamConnection(), 0, evalScope);
    }

    public final Schedulable.N getSchedulable() {
        return this.schedulable;
    }

    public final NodeConnection getUpstreamConnection() {
        NodeConnection nodeConnection = this.upstreamConnection;
        if (nodeConnection != null) {
            return nodeConnection;
        }
        return null;
    }

    public final boolean hasCurrentValue(EvalScope evalScope) {
        return evalScope.getEpoch() == this.epoch;
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public void moveDirectUpstreamToIndirect(Scheduler scheduler, int i, int i2, ScatterSet scatterSet) {
        this.downstreamSet.moveDirectUpstreamToIndirect(scheduler, i, i2, scatterSet);
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public void moveIndirectUpstreamToDirect(Scheduler scheduler, int i, ScatterSet scatterSet, int i2) {
        this.downstreamSet.moveIndirectUpstreamToDirect(scheduler, i, scatterSet, i2);
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public void removeDirectUpstream(Scheduler scheduler, int i) {
        this.lifecycle.setLifecycleState(FilterLifecycleState.Dead.INSTANCE);
        this.downstreamSet.removeDirectUpstream(scheduler, i);
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public void removeDownstream(Schedulable schedulable) {
        this.downstreamSet.remove(schedulable);
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public void removeDownstreamAndDeactivateIfNeeded(Schedulable schedulable, EvalScope evalScope) {
        removeDownstream(schedulable);
        deactivateIfNeeded(evalScope);
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public void removeIndirectUpstream(Scheduler scheduler, int i, ScatterSet scatterSet) {
        this.lifecycle.setLifecycleState(FilterLifecycleState.Dead.INSTANCE);
        this.downstreamSet.removeIndirectUpstream(scheduler, i, scatterSet);
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public void schedule(int i, EvalScope evalScope) {
        if (((Boolean) this.predicate.invoke(evalScope, EventsImplKt.getPushEvent(getUpstreamConnection(), 0, evalScope))).booleanValue()) {
            updateEpoch(evalScope);
            if (GraphKt.scheduleAll(0, this.downstreamSet, evalScope)) {
                return;
            }
            evalScope.scheduleDeactivation(this);
        }
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public void scheduleDeactivationIfNeeded(EvalScope evalScope) {
        if (GraphKt.isEmpty(this.downstreamSet)) {
            evalScope.scheduleDeactivation(this);
        }
    }

    public final void setUpstreamConnection(NodeConnection nodeConnection) {
        this.upstreamConnection = nodeConnection;
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }

    public final void updateEpoch(EvalScope evalScope) {
        this.epoch = evalScope.getEpoch();
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public boolean hasCurrentValue(int i, EvalScope evalScope) {
        return evalScope.getEpoch() == this.epoch;
    }
}
