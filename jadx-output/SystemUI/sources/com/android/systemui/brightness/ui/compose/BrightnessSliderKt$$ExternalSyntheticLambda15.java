package com.android.systemui.brightness.ui.compose;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.DpKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda15 implements Function3 {
    public /* synthetic */ BrightnessSliderDimensions f$0;
    public /* synthetic */ MutableInteractionSource f$1;
    public /* synthetic */ SliderColors f$2;
    public /* synthetic */ boolean f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BrightnessSliderDimensions brightnessSliderDimensions = this.f$0;
        MutableInteractionSource mutableInteractionSource = this.f$1;
        SliderColors sliderColors = this.f$2;
        boolean z = this.f$3;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(194807913, iIntValue, -1, "com.android.systemui.brightness.ui.compose.BrightnessSlider.<anonymous> (BrightnessSlider.kt:234)");
            }
            SliderDefaults.INSTANCE.m1614Thumb9LiSoMs(mutableInteractionSource, null, sliderColors, z, DpKt.m4523DpSizeYgX7TsA(brightnessSliderDimensions.m5544getThumbWidthD9Ej5fM(), brightnessSliderDimensions.m5543getThumbHeightD9Ej5fM()), composer, 196614, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
