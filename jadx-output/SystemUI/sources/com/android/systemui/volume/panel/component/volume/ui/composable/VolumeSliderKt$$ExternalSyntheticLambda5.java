package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.material3.SliderColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.PlatformSliderColors;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeSliderKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ SliderColors f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ PlatformSliderColors f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ SliderHapticsViewModel.Factory f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Function3 f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ VolumeSliderDimensions f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SliderState sliderState = this.f$0;
        Function1 function1 = this.f$1;
        Function0 function0 = this.f$2;
        PlatformSliderColors platformSliderColors = this.f$3;
        Modifier modifier = this.f$4;
        SliderHapticsViewModel.Factory factory = this.f$5;
        Function0 function02 = this.f$6;
        Function3 function3 = this.f$7;
        boolean z = this.f$8;
        VolumeSliderDimensions volumeSliderDimensions = this.f$9;
        SliderColors sliderColors = this.f$10;
        int i = this.f$11;
        int i2 = this.f$12;
        int i3 = this.f$13;
        ((Integer) obj2).intValue();
        VolumeSliderKt.VolumeSlider(sliderState, function1, function0, platformSliderColors, modifier, factory, function02, function3, z, volumeSliderDimensions, sliderColors, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
