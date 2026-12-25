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
/* loaded from: classes3.dex */
public final class MuxDeferredNode extends MuxNode {
    private final Function2 combiner;
    private FastIterable patchData;
    private NodeConnection patches;
    private final Schedulable.M schedulable;
    private final MuxActivator spec;

    public MuxDeferredNode(NameData nameData, MuxLifecycle muxLifecycle, MuxActivator muxActivator, Function2 function2) {
        super(nameData, muxLifecycle);
        this.spec = muxActivator;
        this.combiner = function2;
        this.schedulable = new Schedulable.M(this);
    }

    public final void adjustIndirectPatchNode(Scheduler scheduler, int i, int i2, ScatterSet scatterSet, ScatterSet scatterSet2) {
        if (getDepthTracker().addIndirectUpstream(Integer.valueOf(i), i2) || getDepthTracker().updateIndirectRoots(scatterSet2, scatterSet, this)) {
            getDepthTracker().schedule(scheduler, this);
        }
    }

    @Override // com.android.systemui.kairos.internal.MuxNode
    public void doDeactivate(EvalScope evalScope) {
        if (!GraphKt.isEmpty(getDownstreamSet())) {
            Path$$ExternalSyntheticBUOutline0.m$1("cannot deactivate a node with downstreams");
            return;
        }
        if (getLifecycle().getLifecycleState() instanceof MuxLifecycleState.Active) {
            if (getDepthTracker().isDirty()) {
                Path$$ExternalSyntheticBUOutline0.m$1("cannot deactivate with dirty depth tracker");
                return;
            }
            getLifecycle().setLifecycleState(new MuxLifecycleState.Inactive(this.spec));
            MutableMapK switchedIn = getSwitchedIn();
            MuxDeferredNode$$ExternalSyntheticLambda1 muxDeferredNode$$ExternalSyntheticLambda1 = new MuxDeferredNode$$ExternalSyntheticLambda1();
            muxDeferredNode$$ExternalSyntheticLambda1.f$0 = evalScope;
            VarHandle.storeStoreFence();
            switchedIn.forEach(muxDeferredNode$$ExternalSyntheticLambda1);
            NodeConnection nodeConnection = this.patches;
            if (nodeConnection != null) {
                EventsImplKt.removeDownstreamAndDeactivateIfNeeded(nodeConnection, this.schedulable, evalScope);
            }
        }
    }

    public final Function2 getCombiner() {
        return this.combiner;
    }

    public final FastIterable getPatchData() {
        return this.patchData;
    }

    public final NodeConnection getPatches() {
        return this.patches;
    }

    public final Schedulable.M getSchedulable() {
        return this.schedulable;
    }

    public final MuxActivator getSpec() {
        return this.spec;
    }

    public final void moveDirectPatchNodeToIndirect(Scheduler scheduler, int i, ScatterSet scatterSet) {
        if (getDepthTracker().addIndirectUpstream(null, i) || (DepthTracker.updateIndirectRoots$default(getDepthTracker(), scatterSet, null, this, 2) | getDepthTracker().setIsIndirectRoot(false))) {
            getDepthTracker().schedule(scheduler, this);
        }
    }

    public final void moveIndirectPatchNodeToDirect(Scheduler scheduler, int i, ScatterSet scatterSet) {
        if ((getDepthTracker().removeIndirectUpstream(i) | DepthTracker.updateIndirectRoots$default(getDepthTracker(), null, scatterSet, null, 5)) || getDepthTracker().setIsIndirectRoot(true)) {
            getDepthTracker().schedule(scheduler, this);
        }
    }

    public final void performMove(EvalScope evalScope) {
        FastIterable fastIterable = this.patchData;
        if (fastIterable == null) {
            return;
        }
        this.patchData = null;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        MuxDeferredNode$$ExternalSyntheticLambda0 muxDeferredNode$$ExternalSyntheticLambda0 = new MuxDeferredNode$$ExternalSyntheticLambda0();
        muxDeferredNode$$ExternalSyntheticLambda0.f$0 = arrayList2;
        muxDeferredNode$$ExternalSyntheticLambda0.f$1 = arrayList;
        VarHandle.storeStoreFence();
        fastIterable.forEach(muxDeferredNode$$ExternalSyntheticLambda0);
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            MuxNode.BranchNode branchNode = (MuxNode.BranchNode) getSwitchedIn().remove(arrayList2.get(i));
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
        for (int i2 = 0; i2 < size2; i2++) {
            Pair pair = (Pair) arrayList.get(i2);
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
                branchNode3.setUpstream(activationResultActivate.component1());
                getSwitchedIn().set(objComponent1, branchNode3);
                DepthTracker depthTracker = EventsImplKt.getDepthTracker(branchNode3.getUpstream());
                if (depthTracker.getSnapshotIsDirect()) {
                    getDepthTracker().addDirectUpstream(null, depthTracker.getSnapshotDirectDepth());
                } else {
                    getDepthTracker().addIndirectUpstream(null, depthTracker.getSnapshotIndirectDepth());
                    DepthTracker.updateIndirectRoots$default(getDepthTracker(), depthTracker.getSnapshotIndirectRoots(), null, this, 2);
                }
            }
        }
        int size3 = arrayList3.size();
        for (int i3 = 0; i3 < size3; i3++) {
            EventsImplKt.scheduleDeactivationIfNeeded((NodeConnection) arrayList3.get(i3), evalScope);
        }
        getDepthTracker().propagateChanges(evalScope.getCompactor(), this);
    }

    public final void removeDirectPatchNode(Scheduler scheduler) {
        if (getDepthTracker().setIsIndirectRoot(false)) {
            getDepthTracker().schedule(scheduler, this);
        }
        this.patches = null;
    }

    public final void removeIndirectPatchNode(Scheduler scheduler, int i, ScatterSet scatterSet) {
        if (getDepthTracker().removeIndirectUpstream(i) | DepthTracker.updateIndirectRoots$default(getDepthTracker(), null, scatterSet, null, 5)) {
            getDepthTracker().schedule(scheduler, this);
        }
        this.patches = null;
    }

    public final void scheduleMover(int i, EvalScope evalScope) {
        NodeConnection nodeConnection = this.patches;
        if (nodeConnection == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("mux mover scheduled with unset patches upstream node");
        } else {
            this.patchData = (FastIterable) EventsImplKt.getPushEvent(nodeConnection, 0, evalScope);
            evalScope.scheduleMuxMover(this);
        }
    }

    public final void setPatchData(FastIterable fastIterable) {
        this.patchData = fastIterable;
    }

    public final void setPatches(NodeConnection nodeConnection) {
        this.patches = nodeConnection;
    }

    @Override // com.android.systemui.kairos.internal.MuxNode
    public String toString() {
        return Reflection.getOrCreateKotlinClass(MuxDeferredNode.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + getNameData() + "]";
    }

    @Override // com.android.systemui.kairos.internal.MuxNode
    public void visit(int i, EvalScope evalScope) {
        if (getEpoch() >= evalScope.getEpoch()) {
            Path$$ExternalSyntheticBUOutline0.m$1("node unexpectedly visited multiple times in transaction");
            return;
        }
        if (getDepthTracker().isDirty()) {
            getDepthTracker().applyChanges(evalScope.getScheduler(), getDownstreamSet(), this);
        }
        if (getUpstreamData().isEmpty()) {
            return;
        }
        Object objInvoke = getCombiner().invoke(evalScope, getUpstreamData());
        getUpstreamData().clear();
        getTransactionCache().put(evalScope, objInvoke);
        if (GraphKt.scheduleAll(0, getDownstreamSet(), evalScope)) {
            return;
        }
        evalScope.scheduleDeactivation(this);
    }
}
