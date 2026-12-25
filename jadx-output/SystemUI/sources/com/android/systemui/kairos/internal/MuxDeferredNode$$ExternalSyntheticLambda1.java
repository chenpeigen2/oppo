package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MuxNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MuxDeferredNode$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ EvalScope f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MuxNode.BranchNode branchNode = (MuxNode.BranchNode) obj2;
        EventsImplKt.removeDownstreamAndDeactivateIfNeeded(branchNode.getUpstream(), branchNode.getSchedulable(), this.f$0);
        return Unit.INSTANCE;
    }
}
