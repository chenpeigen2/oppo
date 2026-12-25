package com.android.systemui.kairos.internal;

import androidx.collection.ScatterSet;
import com.android.systemui.kairos.internal.DemuxNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DemuxNode$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ Scheduler f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ ScatterSet f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((DemuxNode.BranchNode) obj2).getDownstreamSet().removeIndirectUpstream(this.f$0, this.f$1, this.f$2);
        return Unit.INSTANCE;
    }
}
