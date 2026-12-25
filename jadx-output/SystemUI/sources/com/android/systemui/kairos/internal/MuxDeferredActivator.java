package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.store.FastIterable;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MuxDeferredActivator implements MuxActivator {
    private final Function2 combiner;
    private final Function1 getPatches;
    private final Function1 getStorage;
    private final NameData nameData;
    private final MutableMapK.Factory storeFactory;

    public static boolean $r8$lambda$t2XOa_aBXs95zqOyH457zRBG7bc(MuxDeferredActivator muxDeferredActivator, EvalScope evalScope, MuxDeferredNode muxDeferredNode) {
        ActivationResult activationResultActivate = ((EventsImpl) muxDeferredActivator.getPatches.invoke(evalScope)).activate(evalScope, muxDeferredNode.getSchedulable());
        if (activationResultActivate == null) {
            muxDeferredNode.getDepthTracker().setIsIndirectRoot(false);
            muxDeferredNode.getDepthTracker().reset(muxDeferredNode);
            return false;
        }
        NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
        boolean z = activationResultActivate.needsEval;
        muxDeferredNode.setPatches(nodeConnectionComponent1);
        if (!EventsImplKt.getDepthTracker(nodeConnectionComponent1).getSnapshotIsDirect() && (muxDeferredNode.getDepthTracker().setIsIndirectRoot(false) | muxDeferredNode.getDepthTracker().addIndirectUpstream(null, EventsImplKt.getDepthTracker(nodeConnectionComponent1).getSnapshotIndirectDepth()) | DepthTracker.updateIndirectRoots$default(muxDeferredNode.getDepthTracker(), EventsImplKt.getDepthTracker(nodeConnectionComponent1).getSnapshotIndirectRoots(), null, muxDeferredNode, 2))) {
            muxDeferredNode.getDepthTracker().schedule(evalScope.getScheduler(), muxDeferredNode);
        }
        if (!z) {
            return true;
        }
        muxDeferredNode.setPatchData((FastIterable) EventsImplKt.getPushEvent(nodeConnectionComponent1, 0, evalScope));
        evalScope.scheduleMuxMover(muxDeferredNode);
        return true;
    }

    public MuxDeferredActivator(NameData nameData, Function1 function1, MutableMapK.Factory factory, Function1 function12, Function2 function2) {
        this.nameData = nameData;
        this.getStorage = function1;
        this.storeFactory = factory;
        this.getPatches = function12;
        this.combiner = function2;
        TaggingKt.forceInit(nameData);
    }

    @Override // com.android.systemui.kairos.internal.MuxActivator
    public Pair<MuxNode, Function0> activate(EvalScope evalScope, MuxLifecycle muxLifecycle) {
        MuxDeferredNode muxDeferredNode = new MuxDeferredNode(this.nameData, muxLifecycle, this, this.combiner);
        MuxKt.initializeUpstream(muxDeferredNode, evalScope, this.getStorage, this.storeFactory);
        MuxKt.initializeDepth(muxDeferredNode);
        muxDeferredNode.getDepthTracker().setIsIndirectRoot(true);
        muxDeferredNode.getDepthTracker().reset(muxDeferredNode);
        if (!muxDeferredNode.getUpstreamData().isEmpty()) {
            muxDeferredNode.schedule(evalScope);
        }
        MuxDeferredActivator$$ExternalSyntheticLambda0 muxDeferredActivator$$ExternalSyntheticLambda0 = new MuxDeferredActivator$$ExternalSyntheticLambda0();
        muxDeferredActivator$$ExternalSyntheticLambda0.f$0 = this;
        muxDeferredActivator$$ExternalSyntheticLambda0.f$1 = evalScope;
        muxDeferredActivator$$ExternalSyntheticLambda0.f$2 = muxDeferredNode;
        VarHandle.storeStoreFence();
        return TuplesKt.to(muxDeferredNode, muxDeferredActivator$$ExternalSyntheticLambda0);
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }
}
