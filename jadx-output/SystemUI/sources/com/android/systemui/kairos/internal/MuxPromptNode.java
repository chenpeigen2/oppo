package com.android.systemui.kairos.internal;

import androidx.collection.ScatterSet;
import com.android.systemui.kairos.internal.MuxLifecycleState;
import com.android.systemui.kairos.internal.MuxNode;
import com.android.systemui.kairos.internal.Schedulable;
import com.android.systemui.kairos.internal.store.FastIterable;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MuxPromptNode extends MuxNode {
    private final Function2 combiner;
    private FastIterable patchData;
    private PatchNode patches;
    private final MuxActivator spec;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PatchNode implements SchedulableNode {
        private final Schedulable.N schedulable = new Schedulable.N(this);
        public NodeConnection upstream;

        public PatchNode() {
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public void adjustDirectUpstream(Scheduler scheduler, int i, int i2) {
            MuxPromptNode.this.adjustDirectUpstream(scheduler, i, i2);
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public void adjustIndirectUpstream(Scheduler scheduler, int i, int i2, ScatterSet scatterSet, ScatterSet scatterSet2) {
            MuxPromptNode.this.adjustIndirectUpstream(scheduler, i, i2, scatterSet, scatterSet2);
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
            MuxPromptNode.this.moveDirectUpstreamToIndirect(scheduler, i, i2, scatterSet);
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public void moveIndirectUpstreamToDirect(Scheduler scheduler, int i, ScatterSet scatterSet, int i2) {
            MuxPromptNode.this.moveIndirectUpstreamToDirect(scheduler, i, scatterSet, i2);
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public void removeDirectUpstream(Scheduler scheduler, int i) {
            MuxPromptNode.this.removeDirectPatchNode(scheduler, i);
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public void removeIndirectUpstream(Scheduler scheduler, int i, ScatterSet scatterSet) {
            MuxPromptNode.this.removeIndirectPatchNode(scheduler, i, scatterSet);
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public void schedule(int i, EvalScope evalScope) {
            FastIterable fastIterable = (FastIterable) EventsImplKt.getPushEvent(getUpstream(), 0, evalScope);
            MuxPromptNode muxPromptNode = MuxPromptNode.this;
            muxPromptNode.setPatchData(fastIterable);
            muxPromptNode.schedule(evalScope);
        }

        public final void setUpstream(NodeConnection nodeConnection) {
            this.upstream = nodeConnection;
        }
    }

    public MuxPromptNode(NameData nameData, MuxLifecycle muxLifecycle, MuxActivator muxActivator, Function2 function2) {
        super(nameData, muxLifecycle);
        this.spec = muxActivator;
        this.combiner = function2;
    }

    @Override // com.android.systemui.kairos.internal.MuxNode
    public void doDeactivate(EvalScope evalScope) {
        if (getLifecycle().getLifecycleState() instanceof MuxLifecycleState.Active) {
            getLifecycle().setLifecycleState(new MuxLifecycleState.Inactive(this.spec));
            MutableMapK switchedIn = getSwitchedIn();
            MuxPromptNode$$ExternalSyntheticLambda1 muxPromptNode$$ExternalSyntheticLambda1 = new MuxPromptNode$$ExternalSyntheticLambda1();
            muxPromptNode$$ExternalSyntheticLambda1.f$0 = evalScope;
            VarHandle.storeStoreFence();
            switchedIn.forEach(muxPromptNode$$ExternalSyntheticLambda1);
            PatchNode patchNode = this.patches;
            if (patchNode != null) {
                EventsImplKt.removeDownstreamAndDeactivateIfNeeded(patchNode.getUpstream(), patchNode.getSchedulable(), evalScope);
            }
        }
    }

    public final FastIterable getPatchData() {
        return this.patchData;
    }

    public final PatchNode getPatches() {
        return this.patches;
    }

    public final void removeDirectPatchNode(Scheduler scheduler, int i) {
        this.patches = null;
        if (getDepthTracker().removeDirectUpstream(i)) {
            getDepthTracker().schedule(scheduler, this);
        }
    }

    public final void removeIndirectPatchNode(Scheduler scheduler, int i, ScatterSet scatterSet) {
        this.patches = null;
        if (getDepthTracker().removeIndirectUpstream(i) || DepthTracker.updateIndirectRoots$default(getDepthTracker(), null, scatterSet, null, 5)) {
            getDepthTracker().schedule(scheduler, this);
        }
    }

    public final void setPatchData(FastIterable fastIterable) {
        this.patchData = fastIterable;
    }

    public final void setPatches(PatchNode patchNode) {
        this.patches = patchNode;
    }

    @Override // com.android.systemui.kairos.internal.MuxNode
    public String toString() {
        return Reflection.getOrCreateKotlinClass(MuxPromptNode.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + getNameData() + "]";
    }

    @Override // com.android.systemui.kairos.internal.MuxNode
    public void visit(int i, EvalScope evalScope) {
        boolean z;
        if (getEpoch() >= evalScope.getEpoch()) {
            Path$$ExternalSyntheticBUOutline0.m$1("node unexpectedly visited multiple times in transaction");
            return;
        }
        FastIterable fastIterable = this.patchData;
        this.patchData = null;
        if (fastIterable != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            MuxPromptNode$$ExternalSyntheticLambda0 muxPromptNode$$ExternalSyntheticLambda0 = new MuxPromptNode$$ExternalSyntheticLambda0();
            muxPromptNode$$ExternalSyntheticLambda0.f$0 = arrayList2;
            muxPromptNode$$ExternalSyntheticLambda0.f$1 = arrayList;
            VarHandle.storeStoreFence();
            fastIterable.forEach(muxPromptNode$$ExternalSyntheticLambda0);
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                MuxNode.BranchNode branchNode = (MuxNode.BranchNode) getSwitchedIn().remove(arrayList2.get(i2));
                if (branchNode != null) {
                    NodeConnection upstream = branchNode.getUpstream();
                    arrayList3.add(upstream);
                    EventsImplKt.removeDownstream(upstream, branchNode.getSchedulable());
                    if (EventsImplKt.getDepthTracker(upstream).getSnapshotIsDirect()) {
                        getDepthTracker().removeDirectUpstream(EventsImplKt.getDepthTracker(upstream).getSnapshotDirectDepth());
                    } else {
                        getDepthTracker().removeIndirectUpstream(EventsImplKt.getDepthTracker(upstream).getSnapshotIndirectDepth());
                        DepthTracker.updateIndirectRoots$default(getDepthTracker(), null, EventsImplKt.getDepthTracker(upstream).getSnapshotIndirectRoots(), null, 5);
                    }
                }
            }
            int size2 = arrayList.size();
            int i3 = 0;
            boolean z2 = false;
            while (true) {
                z = true;
                if (i3 >= size2) {
                    break;
                }
                Pair pair = (Pair) arrayList.get(i3);
                Object objComponent1 = pair.component1();
                EventsImpl eventsImpl = (EventsImpl) pair.component2();
                MuxNode.BranchNode branchNode2 = (MuxNode.BranchNode) getSwitchedIn().remove(objComponent1);
                if (branchNode2 != null) {
                    NodeConnection upstream2 = branchNode2.getUpstream();
                    arrayList3.add(upstream2);
                    EventsImplKt.removeDownstream(upstream2, branchNode2.getSchedulable());
                    if (EventsImplKt.getDepthTracker(upstream2).getSnapshotIsDirect()) {
                        getDepthTracker().removeDirectUpstream(EventsImplKt.getDepthTracker(upstream2).getSnapshotDirectDepth());
                    } else {
                        getDepthTracker().removeIndirectUpstream(EventsImplKt.getDepthTracker(upstream2).getSnapshotIndirectDepth());
                        DepthTracker.updateIndirectRoots$default(getDepthTracker(), null, EventsImplKt.getDepthTracker(upstream2).getSnapshotIndirectRoots(), null, 5);
                    }
                }
                MuxNode.BranchNode branchNode3 = new MuxNode.BranchNode(objComponent1);
                ActivationResult activationResultActivate = eventsImpl.activate(evalScope, branchNode3.getSchedulable());
                if (activationResultActivate != null) {
                    NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
                    boolean z3 = activationResultActivate.needsEval;
                    branchNode3.setUpstream(nodeConnectionComponent1);
                    getSwitchedIn().set(objComponent1, branchNode3);
                    if (z3) {
                        getUpstreamData().set(objComponent1, branchNode3.getUpstream().getDirectUpstream());
                    } else {
                        z2 = true;
                    }
                    DepthTracker depthTracker = EventsImplKt.getDepthTracker(branchNode3.getUpstream());
                    if (depthTracker.getSnapshotIsDirect()) {
                        getDepthTracker().addDirectUpstream(null, depthTracker.getSnapshotDirectDepth());
                    } else {
                        getDepthTracker().addIndirectUpstream(null, depthTracker.getSnapshotIndirectDepth());
                        DepthTracker.updateIndirectRoots$default(getDepthTracker(), depthTracker.getSnapshotIndirectRoots(), null, null, 2);
                    }
                }
                i3++;
            }
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                EventsImplKt.scheduleDeactivationIfNeeded((NodeConnection) arrayList3.get(i4), evalScope);
            }
            DepthTracker depthTracker2 = getDepthTracker();
            if (depthTracker2.snapshotDirectDepth >= depthTracker2.dirty_directDepth && (depthTracker2.snapshotIsDirect || !depthTracker2.dirty_depthIsDirect)) {
                z = false;
            }
            if (z2 || z) {
                if (z) {
                    getDepthTracker().schedule(evalScope.getCompactor(), this);
                }
                schedule(evalScope);
                return;
            }
        }
        DepthTracker depthTracker3 = getDepthTracker();
        if (depthTracker3.snapshotDirectDepth < depthTracker3.dirty_directDepth || (!depthTracker3.snapshotIsDirect && depthTracker3.dirty_depthIsDirect)) {
            getDepthTracker().schedule(evalScope.getCompactor(), this);
        } else if (getDepthTracker().isDirty()) {
            getDepthTracker().applyChanges(evalScope.getScheduler(), getDownstreamSet(), this);
        }
        if (getUpstreamData().isEmpty()) {
            return;
        }
        Object objInvoke = this.combiner.invoke(evalScope, getUpstreamData());
        getUpstreamData().clear();
        getTransactionCache().put(evalScope, objInvoke);
        if (GraphKt.scheduleAll(0, getDownstreamSet(), evalScope)) {
            return;
        }
        evalScope.scheduleDeactivation(this);
    }
}
