package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.LogIndent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SchedulerImpl$drainEval$1$1 implements Function2 {
    public /* synthetic */ EvalScope $evalScope;
    public /* synthetic */ Network $network;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = ((LogIndent) obj).currentLogIndent;
        MuxNode muxNode = (MuxNode) obj2;
        Network network = this.$network;
        EvalScope evalScope = this.$evalScope;
        muxNode.setMarkedForEvaluation(false);
        muxNode.visit(i, evalScope);
        network.deferScopeImpl.drainDeferrals();
        return Unit.INSTANCE;
    }
}
