package com.oplus.systemui.qs.base.seek;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQsVolumeSliderController$$ExternalSyntheticLambda16 implements Function3 {
    public /* synthetic */ OplusQsVolumeSliderController f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusQsVolumeSliderController oplusQsVolumeSliderController = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        float fFloatValue2 = ((Float) obj2).floatValue();
        float fFloatValue3 = ((Float) obj3).floatValue();
        if (oplusQsVolumeSliderController.isNeedtouchFeedback()) {
            OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = (OplusQsBaseToggleSliderLayout) oplusQsVolumeSliderController.mView;
            oplusQsBaseToggleSliderLayout.setTranslationY(fFloatValue);
            oplusQsBaseToggleSliderLayout.setScaleX(fFloatValue2);
            oplusQsBaseToggleSliderLayout.setScaleY(fFloatValue3);
        }
        return Unit.INSTANCE;
    }
}
