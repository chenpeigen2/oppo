package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.DemuxNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1 implements EventsImpl {
    public /* synthetic */ Object $key$inlined;
    public /* synthetic */ DemuxImpl this$0;

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        DemuxNode.BranchNode branchNodeActivate = this.this$0.dmux.activate(evalScope, this.$key$inlined);
        if (branchNodeActivate == null) {
            return null;
        }
        branchNodeActivate.addDownstream(schedulable);
        return new ActivationResult(new NodeConnection(branchNodeActivate, branchNodeActivate), branchNodeActivate.hasCurrentValue(0, evalScope));
    }
}
