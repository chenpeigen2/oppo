package com.android.app.tracing;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class FlowTracing$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ FlowTracing$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m((String) this.f$0, "#emissionCount", this.f$1 ? ListPopupWindow$$ExternalSyntheticOutline0.m(FlowTracing.counter.addAndGet(1), "$") : "");
            default:
                return FlowTracing.m4833$r8$lambda$6Cygf9MwiLhXiWNs1t1kymhyDU((Function0) this.f$0, this.f$1);
        }
    }
}
