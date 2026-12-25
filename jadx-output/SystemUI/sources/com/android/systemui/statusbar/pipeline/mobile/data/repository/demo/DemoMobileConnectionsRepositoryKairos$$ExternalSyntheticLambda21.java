package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import java.util.Set;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda21 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        int i2 = this.f$0;
        Set set = (Set) obj;
        switch (i) {
            case 0:
                return SetsKt___SetsKt.plus((Set<? extends Integer>) set, Integer.valueOf(i2));
            default:
                return SetsKt___SetsKt.minus((Set<? extends Integer>) set, Integer.valueOf(i2));
        }
    }
}
