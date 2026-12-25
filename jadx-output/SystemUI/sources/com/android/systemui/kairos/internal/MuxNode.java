package com.android.systemui.kairos.internal;

import androidx.collection.ScatterSet;
import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.Schedulable;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class MuxNode implements PushNode {
    private final DepthTracker depthTracker;
    private final DownstreamSet downstreamSet;
    private final MuxLifecycle lifecycle;
    public boolean markedForCompaction;
    public boolean markedForEvaluation;
    private final NameData nameData;
    public MutableMapK switchedIn;
    private final TransactionCache transactionCache;
    public MutableMapK upstreamData;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BranchNode implements SchedulableNode {
        public final Object key;
        private final Schedulable.N schedulable = new Schedulable.N(this);
        public NodeConnection upstream;

        public BranchNode(Object obj) {
            this.key = obj;
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public void adjustDirectUpstream(Scheduler scheduler, int i, int i2) {
            MuxNode.this.adjustDirectUpstream(scheduler, i, i2);
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public void adjustIndirectUpstream(Scheduler scheduler, int i, int i2, ScatterSet scatterSet, ScatterSet scatterSet2) {
            MuxNode.this.adjustIndirectUpstream(scheduler, i, i2, scatterSet, scatterSet2);
        }

        public final Object getKey() {
            return this.key;
        }

        public final Schedulable.N getSchedulable() {
            return this.schedulable;
        }

        public final NodeConnection getUpstream() {
            NodeConnection nodeConnection = this.upstream;
            if (nodeConnection != null) {
                return nodeConnection;
            }
            return null;
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public void moveDirectUpstreamToIndirect(Scheduler scheduler, int i, int i2, ScatterSet scatterSet) {
            MuxNode.this.moveDirectUpstreamToIndirect(scheduler, i, i2, scatterSet);
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public void moveIndirectUpstreamToDirect(Scheduler scheduler, int i, ScatterSet scatterSet, int i2) {
            MuxNode.this.moveIndirectUpstreamToDirect(scheduler, i, scatterSet, i2);
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public void removeDirectUpstream(Scheduler scheduler, int i) {
            MuxNode.this.removeDirectUpstream(scheduler, i, this.key);
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public void removeIndirectUpstream(Scheduler scheduler, int i, ScatterSet scatterSet) {
            MuxNode.this.removeIndirectUpstream(scheduler, i, scatterSet, this.key);
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public void schedule(int i, EvalScope evalScope) {
            MuxNode muxNode = MuxNode.this;
            muxNode.getUpstreamData().set(this.key, getUpstream().getDirectUpstream());
            muxNode.schedule(evalScope);
        }

        public final void setUpstream(NodeConnection nodeConnection) {
            this.upstream = nodeConnection;
        }

        public String toString() {
            return "MuxBranchNode(key=" + this.key + ", mux=" + MuxNode.this + ")";
        }
    }

    public MuxNode(NameData nameData, MuxLifecycle muxLifecycle) {
        this.nameData = nameData;
        this.lifecycle = muxLifecycle;
        TaggingKt.forceInit(nameData);
        this.downstreamSet = new DownstreamSet();
        this.depthTracker = new DepthTracker();
        this.transactionCache = new TransactionCache();
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void addDownstream(Schedulable schedulable) {
        this.downstreamSet.add(schedulable);
    }

    public final void adjustDirectUpstream(Scheduler scheduler, int i, int i2) {
        if (this.depthTracker.addDirectUpstream(Integer.valueOf(i), i2)) {
            this.depthTracker.schedule(scheduler, this);
        }
    }

    public final void adjustIndirectUpstream(Scheduler scheduler, int i, int i2, ScatterSet scatterSet, ScatterSet scatterSet2) {
        if (this.depthTracker.addIndirectUpstream(Integer.valueOf(i), i2) || this.depthTracker.updateIndirectRoots(scatterSet2, scatterSet, this instanceof MuxDeferredNode ? (MuxDeferredNode) this : null)) {
            this.depthTracker.schedule(scheduler, this);
        }
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void deactivateIfNeeded(EvalScope evalScope) {
        if (GraphKt.isEmpty(this.downstreamSet)) {
            doDeactivate(evalScope);
        }
    }

    public abstract void doDeactivate(EvalScope evalScope);

    @Override // com.android.systemui.kairos.internal.PushNode
    public final DepthTracker getDepthTracker() {
        return this.depthTracker;
    }

    public final DownstreamSet getDownstreamSet() {
        return this.downstreamSet;
    }

    public final long getEpoch() {
        return this.transactionCache.getEpoch();
    }

    public final MuxLifecycle getLifecycle() {
        return this.lifecycle;
    }

    public final boolean getMarkedForCompaction() {
        return this.markedForCompaction;
    }

    public final boolean getMarkedForEvaluation() {
        return this.markedForEvaluation;
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    @Override // com.android.systemui.kairos.internal.PushNode, com.android.systemui.kairos.internal.PullNode
    public final Object getPushEvent(int i, EvalScope evalScope) {
        return this.transactionCache.getCurrentValue(evalScope);
    }

    public final MutableMapK getSwitchedIn() {
        MutableMapK mutableMapK = this.switchedIn;
        if (mutableMapK != null) {
            return mutableMapK;
        }
        return null;
    }

    public final TransactionCache getTransactionCache() {
        return this.transactionCache;
    }

    public final MutableMapK getUpstreamData() {
        MutableMapK mutableMapK = this.upstreamData;
        if (mutableMapK != null) {
            return mutableMapK;
        }
        return null;
    }

    public final boolean hasCurrentValue(EvalScope evalScope) {
        return getEpoch() == evalScope.getEpoch();
    }

    public final void moveDirectUpstreamToIndirect(Scheduler scheduler, int i, int i2, ScatterSet scatterSet) {
        if ((this.depthTracker.removeDirectUpstream(i) | this.depthTracker.addIndirectUpstream(null, i2)) || DepthTracker.updateIndirectRoots$default(this.depthTracker, scatterSet, null, this instanceof MuxDeferredNode ? (MuxDeferredNode) this : null, 2)) {
            this.depthTracker.schedule(scheduler, this);
        }
    }

    public final void moveIndirectUpstreamToDirect(Scheduler scheduler, int i, ScatterSet scatterSet, int i2) {
        if ((this.depthTracker.removeIndirectUpstream(i) | this.depthTracker.addDirectUpstream(null, i2)) || DepthTracker.updateIndirectRoots$default(this.depthTracker, null, scatterSet, null, 5)) {
            this.depthTracker.schedule(scheduler, this);
        }
    }

    public final void removeDirectUpstream(Scheduler scheduler, int i, Object obj) {
        getSwitchedIn().remove(obj);
        if (this.depthTracker.removeDirectUpstream(i)) {
            this.depthTracker.schedule(scheduler, this);
        }
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void removeDownstream(Schedulable schedulable) {
        this.downstreamSet.remove(schedulable);
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void removeDownstreamAndDeactivateIfNeeded(Schedulable schedulable, EvalScope evalScope) {
        this.downstreamSet.remove(schedulable);
        if (GraphKt.isEmpty(this.downstreamSet)) {
            doDeactivate(evalScope);
        }
    }

    public final void removeIndirectUpstream(Scheduler scheduler, int i, ScatterSet scatterSet, Object obj) {
        getSwitchedIn().remove(obj);
        if (this.depthTracker.removeIndirectUpstream(i) || DepthTracker.updateIndirectRoots$default(this.depthTracker, null, scatterSet, null, 5)) {
            this.depthTracker.schedule(scheduler, this);
        }
    }

    public final void schedule(EvalScope evalScope) {
        this.depthTracker.schedule(evalScope.getScheduler(), this);
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void scheduleDeactivationIfNeeded(EvalScope evalScope) {
        if (GraphKt.isEmpty(this.downstreamSet)) {
            evalScope.scheduleDeactivation(this);
        }
    }

    public final void setMarkedForCompaction(boolean z) {
        this.markedForCompaction = z;
    }

    public final void setMarkedForEvaluation(boolean z) {
        this.markedForEvaluation = z;
    }

    public final void setSwitchedIn(MutableMapK mutableMapK) {
        this.switchedIn = mutableMapK;
    }

    public final void setUpstreamData(MutableMapK mutableMapK) {
        this.upstreamData = mutableMapK;
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }

    public abstract void visit(int i, EvalScope evalScope);

    public final void visitCompact(Scheduler scheduler) {
        if (this.depthTracker.isDirty()) {
            this.depthTracker.applyChanges(scheduler, this.downstreamSet, this);
        }
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final boolean hasCurrentValue(int i, EvalScope evalScope) {
        return getEpoch() == evalScope.getEpoch();
    }
}
