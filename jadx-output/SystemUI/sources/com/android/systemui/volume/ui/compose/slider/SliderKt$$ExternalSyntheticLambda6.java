package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.SliderColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.ranges.ClosedFloatingPointRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ float f$0;
    public /* synthetic */ ClosedFloatingPointRange f$1;
    public /* synthetic */ AnimationSpec f$10;
    public /* synthetic */ Haptics f$11;
    public /* synthetic */ boolean f$12;
    public /* synthetic */ boolean f$13;
    public /* synthetic */ Function3 f$14;
    public /* synthetic */ Function4 f$15;
    public /* synthetic */ int f$16;
    public /* synthetic */ int f$17;
    public /* synthetic */ int f$18;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ AccessibilityParams f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ SliderColors f$8;
    public /* synthetic */ MutableInteractionSource f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f = this.f$0;
        ClosedFloatingPointRange closedFloatingPointRange = this.f$1;
        Function1 function1 = this.f$2;
        Function1 function12 = this.f$3;
        boolean z = this.f$4;
        AccessibilityParams accessibilityParams = this.f$5;
        Modifier modifier = this.f$6;
        float f2 = this.f$7;
        SliderColors sliderColors = this.f$8;
        MutableInteractionSource mutableInteractionSource = this.f$9;
        AnimationSpec animationSpec = this.f$10;
        Haptics haptics = this.f$11;
        boolean z2 = this.f$12;
        boolean z3 = this.f$13;
        Function3 function3 = this.f$14;
        Function4 function4 = this.f$15;
        int i = this.f$16;
        int i2 = this.f$17;
        int i3 = this.f$18;
        ((Integer) obj2).intValue();
        SliderKt.Slider(f, closedFloatingPointRange, function1, function12, z, accessibilityParams, modifier, f2, sliderColors, mutableInteractionSource, animationSpec, haptics, z2, z3, function3, function4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
