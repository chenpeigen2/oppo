package com.android.systemui.brightness.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.util.policy.PolicyRestriction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.IntRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda17 implements Function2 {
    public /* synthetic */ int f$0;
    public /* synthetic */ IntRange f$1;
    public /* synthetic */ boolean f$10;
    public /* synthetic */ Function0 f$11;
    public /* synthetic */ SliderHapticsViewModel.Factory f$12;
    public /* synthetic */ BrightnessSliderDimensions f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ int f$16;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ PolicyRestriction f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ Modifier f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f$0;
        IntRange intRange = this.f$1;
        Function1 function1 = this.f$2;
        Function3 function3 = this.f$3;
        PolicyRestriction policyRestriction = this.f$4;
        Function1 function12 = this.f$5;
        Function1 function13 = this.f$6;
        Function1 function14 = this.f$7;
        boolean z = this.f$8;
        Modifier modifier = this.f$9;
        boolean z2 = this.f$10;
        Function0 function0 = this.f$11;
        SliderHapticsViewModel.Factory factory = this.f$12;
        BrightnessSliderDimensions brightnessSliderDimensions = this.f$13;
        int i2 = this.f$14;
        int i3 = this.f$15;
        int i4 = this.f$16;
        ((Integer) obj2).intValue();
        BrightnessSliderKt.BrightnessSlider(i, intRange, function1, function3, policyRestriction, function12, function13, function14, z, modifier, z2, function0, factory, brightnessSliderDimensions, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }
}
