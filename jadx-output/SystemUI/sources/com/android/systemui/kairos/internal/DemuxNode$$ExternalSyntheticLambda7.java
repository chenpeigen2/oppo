package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.DemuxNode;
import com.android.systemui.kairos.internal.DemuxNode.BranchNode;
import com.android.systemui.kairos.internal.store.MapK;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DemuxNode$$ExternalSyntheticLambda7 implements Function0 {
    public /* synthetic */ DemuxNode f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ EvalScope f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DemuxNode demuxNode = this.f$0;
        Object obj = this.f$1;
        EvalScope evalScope = this.f$2;
        DemuxNode.BranchNode branchNode = demuxNode.new BranchNode(obj);
        if (evalScope.getEpoch() == demuxNode.epoch && ((MapK) EventsImplKt.getPushEvent(demuxNode.getUpstreamConnection(), 0, evalScope)).containsKey(obj)) {
            branchNode.updateBranchEpoch(evalScope);
        }
        return branchNode;
    }
}
