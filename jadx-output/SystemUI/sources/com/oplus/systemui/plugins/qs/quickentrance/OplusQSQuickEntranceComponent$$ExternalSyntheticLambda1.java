package com.oplus.systemui.plugins.qs.quickentrance;

import com.oplus.systemui.plugins.qs.quickentrance.OplusQSQuickEntranceComponent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusQSQuickEntranceComponent$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OplusQSQuickEntranceComponent$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                OplusQSQuickEntranceComponent.Companion companion = OplusQSQuickEntranceComponent.Companion;
                Boolean bool2 = (Boolean) ((Function1) obj3).invoke(bool);
                bool2.booleanValue();
                return bool2;
            default:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                return OplusQSQuickEntranceComponent.m10398$r8$lambda$OJ9G9bvcfFjibdhKSq6GhuWOrI((OplusQSQuickEntranceComponent) obj3, fFloatValue);
        }
    }
}
