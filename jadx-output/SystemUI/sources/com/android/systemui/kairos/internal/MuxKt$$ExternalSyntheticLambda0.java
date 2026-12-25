package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MuxNode;
import com.android.systemui.kairos.internal.MuxNode.BranchNode;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class MuxKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ MuxNode f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ EvalScope f$2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [kotlin.Triple] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MuxNode muxNode = this.f$0;
        List list = this.f$1;
        EvalScope evalScope = this.f$2;
        MuxNode.BranchNode branchNode = muxNode.new BranchNode(obj);
        ActivationResult activationResultActivate = ((EventsImpl) obj2).activate(evalScope, branchNode.getSchedulable());
        if (activationResultActivate != null) {
            NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
            boolean z = activationResultActivate.needsEval;
            branchNode.setUpstream(nodeConnectionComponent1);
            triple = new Triple(obj, branchNode, z ? nodeConnectionComponent1.getDirectUpstream() : null);
        }
        list.add(triple);
        return Unit.INSTANCE;
    }
}
