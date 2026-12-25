package com.android.systemui.kairos;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BuildScopeKt$$ExternalSyntheticLambda28 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;

    public /* synthetic */ BuildScopeKt$$ExternalSyntheticLambda28(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Function1 function1 = this.f$0;
        switch (i) {
            case 0:
                break;
            case 1:
                function1.invoke((EffectScope) obj);
                break;
            default:
                function1.invoke((TransactionEffectScope) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
