package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import java.util.Set;
import kotlin.Pair;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda31 implements Function3 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda31(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                return ((TelephonyCallbackState) obj2).applyEvent((CallbackEvent) obj3);
            default:
                Pair pair = (Pair) obj2;
                return SetsKt___SetsKt.plus(SetsKt___SetsKt.minus((Set) obj3, (Iterable) pair.component2()), (Iterable) pair.component1());
        }
    }
}
