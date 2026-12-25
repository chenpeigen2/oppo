package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.animation.core.Animatable;
import androidx.compose.material3.SliderState;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.volume.ui.compose.slider.Haptics;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SliderKt$Slider$4$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ Haptics f$1;
    public /* synthetic */ SliderHapticsViewModel f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SliderState sliderState = this.f$0;
        Haptics haptics = this.f$1;
        SliderHapticsViewModel sliderHapticsViewModel = this.f$2;
        Animatable animatable = (Animatable) obj;
        sliderState.setValue(((Number) animatable.getValue()).floatValue());
        if ((haptics instanceof Haptics.Enabled) && !((Haptics.Enabled) haptics).isDiscrete() && sliderHapticsViewModel != null) {
            sliderHapticsViewModel.onValueChange(((Number) animatable.getValue()).floatValue());
        }
        return Unit.INSTANCE;
    }
}
