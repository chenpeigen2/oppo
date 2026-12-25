package com.android.systemui.kairos.internal;

import androidx.collection.ScatterSet;
import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.DemuxLifecycleState;
import com.android.systemui.kairos.internal.Schedulable;
import com.android.systemui.kairos.internal.store.MapK;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DemuxNode implements SchedulableNode {
    private final MutableMapK branchNodeByKey;
    public long epoch;
    private final DemuxLifecycle lifecycle;
    private final NameData nameData;
    private final Schedulable.N schedulable;
    private final DemuxActivator spec;
    public NodeConnection upstreamConnection;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BranchNode implements PushNode {
        public final Object key;
        private final DownstreamSet downstreamSet = new DownstreamSet();
        public long branchEpoch = Long.MIN_VALUE;

        public BranchNode(Object obj) {
            this.key = obj;
        }

        @Override // com.android.systemui.kairos.internal.PushNode
        public void addDownstream(Schedulable schedulable) {
            this.downstreamSet.add(schedulable);
        }

        @Override // com.android.systemui.kairos.internal.PushNode
        public void deactivateIfNeeded(EvalScope evalScope) {
            if (GraphKt.isEmpty(this.downstreamSet)) {
                DemuxNode.this.removeDownstreamAndDeactivateIfNeeded(this.key, evalScope);
            }
        }

        @Override // com.android.systemui.kairos.internal.PushNode
        public DepthTracker getDepthTracker() {
            return EventsImplKt.getDepthTracker(DemuxNode.this.getUpstreamConnection());
        }

        public final DownstreamSet getDownstreamSet() {
            return this.downstreamSet;
        }

        public final Object getKey() {
            return this.key;
        }

        @Override // com.android.systemui.kairos.internal.PushNode, com.android.systemui.kairos.internal.PullNode
        public Object getPushEvent(int i, EvalScope evalScope) {
            return DemuxNode.this.getPushEvent(i, evalScope, this.key);
        }

        @Override // com.android.systemui.kairos.internal.PushNode
        public boolean hasCurrentValue(int i, EvalScope evalScope) {
            return this.branchEpoch == evalScope.getEpoch();
        }

        @Override // com.android.systemui.kairos.internal.PushNode
        public void removeDownstream(Schedulable schedulable) {
            this.downstreamSet.remove(schedulable);
        }

        @Override // com.android.systemui.kairos.internal.PushNode
        public void removeDownstreamAndDeactivateIfNeeded(Schedulable schedulable, EvalScope evalScope) {
            this.downstreamSet.remove(schedulable);
            if (GraphKt.isEmpty(this.downstreamSet)) {
                DemuxNode.this.removeDownstreamAndDeactivateIfNeeded(this.key, evalScope);
            }
        }

        public final void schedule(int i, EvalScope evalScope) {
            updateBranchEpoch(evalScope);
            if (GraphKt.scheduleAll(0, this.downstreamSet, evalScope)) {
                return;
            }
            evalScope.scheduleDeactivation(this);
        }

        @Override // com.android.systemui.kairos.internal.PushNode
        public void scheduleDeactivationIfNeeded(EvalScope evalScope) {
            if (GraphKt.isEmpty(this.downstreamSet)) {
                evalScope.scheduleDeactivation(this);
            }
        }

        public final void updateBranchEpoch(EvalScope evalScope) {
            this.branchEpoch = evalScope.getEpoch();
        }
    }

    /* renamed from: $r8$lambda$WUoDzZ9QfO715kQv8CCk-2AB7fg, reason: not valid java name */
    public static Unit m5825$r8$lambda$WUoDzZ9QfO715kQv8CCk2AB7fg(DemuxNode demuxNode, EvalScope evalScope, Object obj) {
        if (demuxNode.branchNodeByKey.containsKey(obj)) {
            ((BranchNode) demuxNode.branchNodeByKey.getValue(obj)).schedule(0, evalScope);
        }
        return Unit.INSTANCE;
    }

    public DemuxNode(NameData nameData, MutableMapK mutableMapK, DemuxLifecycle demuxLifecycle, DemuxActivator demuxActivator) {
        this.nameData = nameData;
        this.branchNodeByKey = mutableMapK;
        this.lifecycle = demuxLifecycle;
        this.spec = demuxActivator;
        TaggingKt.forceInit(nameData);
        this.schedulable = new Schedulable.N(this);
        this.epoch = Long.MIN_VALUE;
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public void adjustDirectUpstream(Scheduler scheduler, int i, int i2) {
        MutableMapK mutableMapK = this.branchNodeByKey;
        DemuxNode$$ExternalSyntheticLambda4 demuxNode$$ExternalSyntheticLambda4 = new DemuxNode$$ExternalSyntheticLambda4();
        demuxNode$$ExternalSyntheticLambda4.f$0 = scheduler;
        demuxNode$$ExternalSyntheticLambda4.f$1 = i;
        demuxNode$$ExternalSyntheticLambda4.f$2 = i2;
        VarHandle.storeStoreFence();
        mutableMapK.forEach(demuxNode$$ExternalSyntheticLambda4);
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public void adjustIndirectUpstream(Scheduler scheduler, int i, int i2, ScatterSet scatterSet, ScatterSet scatterSet2) {
        MutableMapK mutableMapK = this.branchNodeByKey;
        DemuxNode$$ExternalSyntheticLambda0 demuxNode$$ExternalSyntheticLambda0 = new DemuxNode$$ExternalSyntheticLambda0();
        demuxNode$$ExternalSyntheticLambda0.f$0 = scheduler;
        demuxNode$$ExternalSyntheticLambda0.f$1 = i;
        demuxNode$$ExternalSyntheticLambda0.f$2 = i2;
        demuxNode$$ExternalSyntheticLambda0.f$3 = scatterSet;
        demuxNode$$ExternalSyntheticLambda0.f$4 = scatterSet2;
        VarHandle.storeStoreFence();
        mutableMapK.forEach(demuxNode$$ExternalSyntheticLambda0);
    }

    public final BranchNode getAndMaybeAddDownstream(EvalScope evalScope, Object obj) {
        MutableMapK mutableMapK = this.branchNodeByKey;
        DemuxNode$$ExternalSyntheticLambda7 demuxNode$$ExternalSyntheticLambda7 = new DemuxNode$$ExternalSyntheticLambda7();
        demuxNode$$ExternalSyntheticLambda7.f$0 = this;
        demuxNode$$ExternalSyntheticLambda7.f$1 = obj;
        demuxNode$$ExternalSyntheticLambda7.f$2 = evalScope;
        VarHandle.storeStoreFence();
        return (BranchNode) mutableMapK.getOrPut(obj, demuxNode$$ExternalSyntheticLambda7);
    }

    public final DemuxLifecycle getLifecycle() {
        return this.lifecycle;
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    public final Object getPushEvent(int i, EvalScope evalScope, Object obj) {
        return ((MapK) EventsImplKt.getPushEvent(getUpstreamConnection(), 0, evalScope)).getValue(obj);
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

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public void moveDirectUpstreamToIndirect(Scheduler scheduler, int i, int i2, ScatterSet scatterSet) {
        MutableMapK mutableMapK = this.branchNodeByKey;
        DemuxNode$$ExternalSyntheticLambda5 demuxNode$$ExternalSyntheticLambda5 = new DemuxNode$$ExternalSyntheticLambda5(1);
        demuxNode$$ExternalSyntheticLambda5.f$0 = scheduler;
        demuxNode$$ExternalSyntheticLambda5.f$1 = i;
        demuxNode$$ExternalSyntheticLambda5.f$3 = i2;
        demuxNode$$ExternalSyntheticLambda5.f$2 = scatterSet;
        VarHandle.storeStoreFence();
        mutableMapK.forEach(demuxNode$$ExternalSyntheticLambda5);
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public void moveIndirectUpstreamToDirect(Scheduler scheduler, int i, ScatterSet scatterSet, int i2) {
        MutableMapK mutableMapK = this.branchNodeByKey;
        DemuxNode$$ExternalSyntheticLambda5 demuxNode$$ExternalSyntheticLambda5 = new DemuxNode$$ExternalSyntheticLambda5(0);
        demuxNode$$ExternalSyntheticLambda5.f$0 = scheduler;
        demuxNode$$ExternalSyntheticLambda5.f$1 = i;
        demuxNode$$ExternalSyntheticLambda5.f$2 = scatterSet;
        demuxNode$$ExternalSyntheticLambda5.f$3 = i2;
        VarHandle.storeStoreFence();
        mutableMapK.forEach(demuxNode$$ExternalSyntheticLambda5);
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public void removeDirectUpstream(Scheduler scheduler, int i) {
        this.lifecycle.setLifecycleState(DemuxLifecycleState.Dead.INSTANCE);
        MutableMapK mutableMapK = this.branchNodeByKey;
        DemuxNode$$ExternalSyntheticLambda2 demuxNode$$ExternalSyntheticLambda2 = new DemuxNode$$ExternalSyntheticLambda2();
        demuxNode$$ExternalSyntheticLambda2.f$0 = scheduler;
        demuxNode$$ExternalSyntheticLambda2.f$1 = i;
        VarHandle.storeStoreFence();
        mutableMapK.forEach(demuxNode$$ExternalSyntheticLambda2);
    }

    public final void removeDownstreamAndDeactivateIfNeeded(Object obj, EvalScope evalScope) {
        this.branchNodeByKey.remove(obj);
        if (this.branchNodeByKey.isEmpty()) {
            this.lifecycle.setLifecycleState(new DemuxLifecycleState.Inactive(this.spec));
            EventsImplKt.removeDownstreamAndDeactivateIfNeeded(getUpstreamConnection(), this.schedulable, evalScope);
        }
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public void removeIndirectUpstream(Scheduler scheduler, int i, ScatterSet scatterSet) {
        this.lifecycle.setLifecycleState(DemuxLifecycleState.Dead.INSTANCE);
        MutableMapK mutableMapK = this.branchNodeByKey;
        DemuxNode$$ExternalSyntheticLambda3 demuxNode$$ExternalSyntheticLambda3 = new DemuxNode$$ExternalSyntheticLambda3();
        demuxNode$$ExternalSyntheticLambda3.f$0 = scheduler;
        demuxNode$$ExternalSyntheticLambda3.f$1 = i;
        demuxNode$$ExternalSyntheticLambda3.f$2 = scatterSet;
        VarHandle.storeStoreFence();
        mutableMapK.forEach(demuxNode$$ExternalSyntheticLambda3);
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public void schedule(int i, EvalScope evalScope) {
        MapK mapK = (MapK) EventsImplKt.getPushEvent(getUpstreamConnection(), 0, evalScope);
        updateEpoch(evalScope);
        DemuxNode$$ExternalSyntheticLambda1 demuxNode$$ExternalSyntheticLambda1 = new DemuxNode$$ExternalSyntheticLambda1();
        demuxNode$$ExternalSyntheticLambda1.f$0 = this;
        demuxNode$$ExternalSyntheticLambda1.f$2 = evalScope;
        VarHandle.storeStoreFence();
        mapK.forEach(demuxNode$$ExternalSyntheticLambda1);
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
}
