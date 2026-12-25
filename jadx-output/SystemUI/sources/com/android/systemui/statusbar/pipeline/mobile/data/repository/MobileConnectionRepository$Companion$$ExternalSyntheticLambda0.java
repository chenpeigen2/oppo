package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionRepository$Companion$$ExternalSyntheticLambda0 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Integer) obj2).intValue();
        if (((Boolean) obj3).booleanValue()) {
            iIntValue++;
        }
        return Integer.valueOf(iIntValue);
    }
}
