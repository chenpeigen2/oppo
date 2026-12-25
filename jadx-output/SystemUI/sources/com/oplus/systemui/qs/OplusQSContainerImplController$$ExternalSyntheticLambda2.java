package com.oplus.systemui.qs;

import com.android.systemui.DependencyEx;
import com.android.systemui.animation.TransCalculator;
import com.android.systemui.panelanimation.LevelPositionAlgorithm;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSContainerImplController$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ OplusQSContainerImplController f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float space;
        boolean z = this.f$0;
        OplusQSContainerImplController oplusQSContainerImplController = this.f$1;
        int iIntValue = ((Integer) obj).intValue();
        if (z) {
            space = 0.0f;
        } else {
            float paddingWithIndex = ((LevelPositionAlgorithm) DependencyEx.sDependency.getDependency(LevelPositionAlgorithm.class)).getPaddingWithIndex(iIntValue, 0, null);
            TransCalculator transCalculator = TransCalculator.INSTANCE;
            float f = oplusQSContainerImplController.mPanelHeight;
            transCalculator.getClass();
            space = TransCalculator.getSpace(f, iIntValue) + paddingWithIndex;
        }
        return Float.valueOf(space);
    }
}
