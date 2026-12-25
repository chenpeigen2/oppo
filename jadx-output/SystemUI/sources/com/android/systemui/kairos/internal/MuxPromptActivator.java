package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.MuxPromptNode;
import com.android.systemui.kairos.internal.MuxPromptNode.PatchNode;
import com.android.systemui.kairos.internal.store.FastIterable;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MuxPromptActivator implements MuxActivator {
    private final Function2 combiner;
    private final Function1 getPatches;
    private final Function1 getStorage;
    private final NameData nameData;
    private final MutableMapK.Factory storeFactory;

    public MuxPromptActivator(NameData nameData, Function1 function1, MutableMapK.Factory factory, Function1 function12, Function2 function2) {
        this.nameData = nameData;
        this.getStorage = function1;
        this.storeFactory = factory;
        this.getPatches = function12;
        this.combiner = function2;
        TaggingKt.forceInit(nameData);
    }

    @Override // com.android.systemui.kairos.internal.MuxActivator
    public Pair activate(EvalScope evalScope, MuxLifecycle muxLifecycle) {
        NodeConnection upstream;
        MuxPromptNode muxPromptNode = new MuxPromptNode(this.nameData, muxLifecycle, this, this.combiner);
        MuxKt.initializeUpstream(muxPromptNode, evalScope, this.getStorage, this.storeFactory);
        MuxPromptNode.PatchNode patchNode = muxPromptNode.new PatchNode();
        ActivationResult activationResultActivate = ((EventsImpl) this.getPatches.invoke(evalScope)).activate(evalScope, patchNode.getSchedulable());
        if (activationResultActivate != null) {
            NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
            boolean z = activationResultActivate.needsEval;
            patchNode.setUpstream(nodeConnectionComponent1);
            muxPromptNode.setPatches(patchNode);
            if (z) {
                muxPromptNode.setPatchData((FastIterable) EventsImplKt.getPushEvent(nodeConnectionComponent1, 0, evalScope));
            }
        }
        MuxKt.initializeDepth(muxPromptNode);
        MuxPromptNode.PatchNode patches = muxPromptNode.getPatches();
        if (patches != null && (upstream = patches.getUpstream()) != null) {
            if (EventsImplKt.getDepthTracker(upstream).getSnapshotIsDirect()) {
                muxPromptNode.getDepthTracker().addDirectUpstream(null, EventsImplKt.getDepthTracker(upstream).getSnapshotDirectDepth());
            } else {
                muxPromptNode.getDepthTracker().addIndirectUpstream(null, EventsImplKt.getDepthTracker(upstream).getSnapshotIndirectDepth());
                DepthTracker.updateIndirectRoots$default(muxPromptNode.getDepthTracker(), EventsImplKt.getDepthTracker(upstream).getSnapshotIndirectRoots(), null, null, 2);
            }
        }
        muxPromptNode.getDepthTracker().reset(null);
        if (muxPromptNode.getPatchData() != null || !muxPromptNode.getUpstreamData().isEmpty()) {
            muxPromptNode.schedule(evalScope);
        }
        if (muxPromptNode.getPatches() == null && muxPromptNode.getSwitchedIn().isEmpty()) {
            return null;
        }
        return TuplesKt.to(muxPromptNode, null);
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }
}
