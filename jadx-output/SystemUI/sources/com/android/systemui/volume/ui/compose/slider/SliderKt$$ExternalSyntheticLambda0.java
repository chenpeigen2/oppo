package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda0 implements Function4 {
    public /* synthetic */ MutableInteractionSource f$0;
    public /* synthetic */ SliderColors f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        MutableInteractionSource mutableInteractionSource = this.f$0;
        SliderColors sliderColors = this.f$1;
        boolean z = this.f$2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if (composer.shouldExecute((iIntValue & 129) != 128, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1810377459, iIntValue, -1, "com.android.systemui.volume.ui.compose.slider.Slider.<anonymous> (Slider.kt:139)");
            }
            SliderDefaults.INSTANCE.m1614Thumb9LiSoMs(mutableInteractionSource, null, sliderColors, z, 0L, composer, 196608, 18);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
