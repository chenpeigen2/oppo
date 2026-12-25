package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MuxLifecycleState;
import com.android.systemui.kairos.internal.util.HashStringKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MuxLifecycle implements EventsImpl {
    private MuxLifecycleState lifecycleState;

    public MuxLifecycle(MuxLifecycleState muxLifecycleState) {
        this.lifecycleState = muxLifecycleState;
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        MuxLifecycleState muxLifecycleState = this.lifecycleState;
        if (muxLifecycleState instanceof MuxLifecycleState.Dead) {
            return null;
        }
        if (muxLifecycleState instanceof MuxLifecycleState.Active) {
            MuxLifecycleState.Active active = (MuxLifecycleState.Active) muxLifecycleState;
            active.getNode().addDownstream(schedulable);
            return new ActivationResult(new NodeConnection(active.getNode(), active.getNode()), active.getNode().getEpoch() == evalScope.getEpoch());
        }
        if (!(muxLifecycleState instanceof MuxLifecycleState.Inactive)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        Pair<MuxNode, Function0> pairActivate = ((MuxLifecycleState.Inactive) muxLifecycleState).getSpec().activate(evalScope, this);
        this.lifecycleState = pairActivate == null ? MuxLifecycleState.Dead.INSTANCE : new MuxLifecycleState.Active(pairActivate.getFirst());
        if (pairActivate == null) {
            return null;
        }
        MuxNode muxNode = (MuxNode) pairActivate.component1();
        Function0 function0 = (Function0) pairActivate.component2();
        if (function0 == null || ((Boolean) function0.invoke()).booleanValue() || !muxNode.getSwitchedIn().isEmpty()) {
            muxNode.addDownstream(schedulable);
            return new ActivationResult(new NodeConnection(muxNode, muxNode), false);
        }
        this.lifecycleState = MuxLifecycleState.Dead.INSTANCE;
        return null;
    }

    public final MuxLifecycleState getLifecycleState() {
        return this.lifecycleState;
    }

    public final void setLifecycleState(MuxLifecycleState muxLifecycleState) {
        this.lifecycleState = muxLifecycleState;
    }

    public String toString() {
        return "MuxLifecycle[" + HashStringKt.getHashString(this) + "][" + this.lifecycleState + "]";
    }
}
