package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FlowColumnOverflowScopeImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlowColumnOverflowScopeImpl f$0;

    public /* synthetic */ FlowColumnOverflowScopeImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int itemCount$foundation_layout;
        int i = this.$r8$classId;
        FlowColumnOverflowScopeImpl flowColumnOverflowScopeImpl = this.f$0;
        switch (i) {
            case 0:
                itemCount$foundation_layout = flowColumnOverflowScopeImpl.state.getItemCount$foundation_layout();
                break;
            default:
                itemCount$foundation_layout = flowColumnOverflowScopeImpl.state.getItemShown$foundation_layout();
                break;
        }
        return Integer.valueOf(itemCount$foundation_layout);
    }
}
