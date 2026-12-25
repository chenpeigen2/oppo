package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MuxNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class MuxKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ MuxNode f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MuxNode muxNode = this.f$0;
        NodeConnection upstream = ((MuxNode.BranchNode) obj2).getUpstream();
        if (EventsImplKt.getDepthTracker(upstream).getSnapshotIsDirect()) {
            muxNode.getDepthTracker().addDirectUpstream(null, EventsImplKt.getDepthTracker(upstream).getSnapshotDirectDepth());
        } else {
            muxNode.getDepthTracker().addIndirectUpstream(null, EventsImplKt.getDepthTracker(upstream).getSnapshotIndirectDepth());
            DepthTracker.updateIndirectRoots$default(muxNode.getDepthTracker(), EventsImplKt.getDepthTracker(upstream).getSnapshotIndirectRoots(), null, muxNode instanceof MuxDeferredNode ? (MuxDeferredNode) muxNode : null, 2);
        }
        return Unit.INSTANCE;
    }
}
