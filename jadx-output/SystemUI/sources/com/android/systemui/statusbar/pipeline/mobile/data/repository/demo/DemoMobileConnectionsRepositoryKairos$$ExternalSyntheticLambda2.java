package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda2 implements Function3 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Set setPlus;
        switch (this.$r8$classId) {
            case 0:
                Integer num = (Integer) obj2;
                num.intValue();
                return (DemoMobileConnectionRepositoryKairos) ((Map) obj3).get(num);
            case 1:
                return (Set) ((Function1) obj2).invoke((Set) obj3);
            default:
                Set set = (Set) obj2;
                Integer num2 = (Integer) obj3;
                return (num2 == null || (setPlus = SetsKt___SetsKt.plus((Set<? extends Integer>) set, num2)) == null) ? set : setPlus;
        }
    }
}
