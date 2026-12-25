package com.android.systemui.shared.condition;

import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CombinedCondition$lazilyEvaluate$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Collection f$1;
    public /* synthetic */ List f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CombinedCondition$lazilyEvaluate$1.invokeSuspend$cancelAllExcept(this.f$0, this.f$1, this.f$2, -1);
        return Unit.INSTANCE;
    }
}
