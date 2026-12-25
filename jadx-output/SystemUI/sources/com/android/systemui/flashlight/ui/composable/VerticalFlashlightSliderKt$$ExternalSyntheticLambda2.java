package com.android.systemui.flashlight.ui.composable;

import androidx.compose.material3.SliderColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ IntRange f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ SliderHapticsViewModel.Factory f$5;
    public /* synthetic */ SliderColors f$6;
    public /* synthetic */ Modifier f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        IntRange intRange = this.f$0;
        Function1 function1 = this.f$1;
        Function1 function12 = this.f$2;
        boolean z = this.f$3;
        int i = this.f$4;
        SliderHapticsViewModel.Factory factory = this.f$5;
        SliderColors sliderColors = this.f$6;
        Modifier modifier = this.f$7;
        int i2 = this.f$8;
        int i3 = this.f$9;
        ((Integer) obj2).intValue();
        VerticalFlashlightSliderKt.VerticalFlashlightSlider(intRange, function1, function12, z, i, factory, sliderColors, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
