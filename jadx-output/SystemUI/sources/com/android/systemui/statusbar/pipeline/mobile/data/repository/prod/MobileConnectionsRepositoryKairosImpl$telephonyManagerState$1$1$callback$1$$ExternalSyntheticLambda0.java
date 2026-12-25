package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        int i2 = this.f$0;
        Pair pair = (Pair) obj;
        switch (i) {
            case 0:
                return TuplesKt.to((Integer) pair.component1(), SetsKt___SetsKt.minus((Set<? extends Integer>) pair.component2(), Integer.valueOf(i2)));
            case 1:
                return TuplesKt.to((Integer) pair.component1(), SetsKt___SetsKt.plus((Set<? extends Integer>) pair.component2(), Integer.valueOf(i2)));
            default:
                return TuplesKt.to(Integer.valueOf(i2), (Set) pair.component2());
        }
    }
}
