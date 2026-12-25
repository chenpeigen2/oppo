package com.oplus.systemui.panelanimation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final /* synthetic */ class LevelPositionAlgorithmImpl$checkNeedUpdateFluidView$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f;
        int iIntValue = ((Number) obj).intValue();
        LevelPositionAlgorithmImpl levelPositionAlgorithmImpl = (LevelPositionAlgorithmImpl) this.receiver;
        int index = levelPositionAlgorithmImpl.getIndex(iIntValue, 1);
        if (iIntValue == 0) {
            f = 0.0f;
        } else {
            float gapWithIndex = levelPositionAlgorithmImpl.getGapWithIndex(index);
            levelPositionAlgorithmImpl.fluidDelta += gapWithIndex;
            f = gapWithIndex;
        }
        return Float.valueOf(f);
    }
}
