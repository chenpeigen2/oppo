package com.oplus.systemui.qs.slider;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OplusQsBrightnessSliderController$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQsBrightnessSliderController f$0;

    public /* synthetic */ OplusQsBrightnessSliderController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        OplusQsBrightnessSliderController oplusQsBrightnessSliderController = this.f$0;
        ((Boolean) obj).getClass();
        switch (i) {
            case 0:
                return Boolean.valueOf(OplusQsBrightnessSliderController.m10441$r8$lambda$Hr3tX3lJhJWEDZdRvBdKNeuknA(oplusQsBrightnessSliderController));
            default:
                oplusQsBrightnessSliderController.updateViewEnable();
                return Unit.INSTANCE;
        }
    }
}
