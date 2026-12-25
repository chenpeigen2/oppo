package com.android.systemui.power.domain.interactor;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class PowerInteractor$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean z = false;
        if (PowerInteractor.emitDuplicateWakefulnessValue) {
            PowerInteractor.emitDuplicateWakefulnessValue = false;
        } else if (zBooleanValue == zBooleanValue2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
