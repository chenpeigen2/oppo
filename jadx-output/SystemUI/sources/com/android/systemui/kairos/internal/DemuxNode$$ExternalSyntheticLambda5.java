package com.android.systemui.kairos.internal;

import androidx.collection.ScatterSet;
import com.android.systemui.kairos.internal.DemuxNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DemuxNode$$ExternalSyntheticLambda5 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Scheduler f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ ScatterSet f$2;
    public /* synthetic */ int f$3;

    public /* synthetic */ DemuxNode$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((DemuxNode.BranchNode) obj2).getDownstreamSet().moveIndirectUpstreamToDirect(this.f$0, this.f$1, this.f$2, this.f$3);
                break;
            default:
                ((DemuxNode.BranchNode) obj2).getDownstreamSet().moveDirectUpstreamToIndirect(this.f$0, this.f$1, this.f$3, this.f$2);
                break;
        }
        return Unit.INSTANCE;
    }
}
