package com.android.systemui.flashlight.ui.composable;

import androidx.compose.material3.SliderState;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda16 implements Function1 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SliderState sliderState = this.f$0;
        float f = this.f$1;
        return Integer.valueOf(((Density) obj).mo233roundToPx0680j_4(Dp.m4514constructorimpl((sliderState.getValue() / f) * Specs.INSTANCE.m5773getTRACK_LENGTHD9Ej5fM())));
    }
}
