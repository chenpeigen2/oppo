package com.oplus.systemui.separate;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusSimpleQSManagerImpl$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusSimpleQSManagerImpl f$0;

    public /* synthetic */ OplusSimpleQSManagerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        OplusSimpleQSManagerImpl oplusSimpleQSManagerImpl = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        ((Float) obj2).getClass();
        switch (i) {
            case 0:
                return OplusSimpleQSManagerImpl.$r8$lambda$XuTJvBY7BsfNd3iHC5b_8jOn9wA(oplusSimpleQSManagerImpl, fFloatValue);
            case 1:
                return OplusSimpleQSManagerImpl.$r8$lambda$3n1BsfSEkdb2gxnwODpdY7x3YOo(oplusSimpleQSManagerImpl, fFloatValue);
            default:
                return OplusSimpleQSManagerImpl.$r8$lambda$iMXGeQyyrfXJ7yGfUprR13c0VJo(oplusSimpleQSManagerImpl, fFloatValue);
        }
    }
}
