package com.android.systemui.kairos.internal;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MutableStateImpl$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableStateImpl f$0;

    public /* synthetic */ MutableStateImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MutableStateImpl mutableStateImpl = this.f$0;
        EvalScope evalScope = (EvalScope) obj;
        switch (i) {
            case 0:
                return MutableStateImpl.m5828$r8$lambda$GFY1IDi1i0jALXq9SbHFPPtIbk(mutableStateImpl, evalScope);
            case 1:
                return MutableStateImpl.$r8$lambda$ERhZ7C8lKVonDEqC9XtmXeEmJhw(mutableStateImpl, evalScope);
            default:
                return MutableStateImpl.m5829$r8$lambda$haVDzlOvfgSxSkUPnnC4NQ_y58(mutableStateImpl);
        }
    }
}
