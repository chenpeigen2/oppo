package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.animation.core.Animatable;
import androidx.compose.material3.SliderState;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.volume.ui.compose.slider.Haptics;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ SliderHapticsViewModel f$2;
    public /* synthetic */ Haptics f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ Animatable f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SliderState sliderState = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        SliderHapticsViewModel sliderHapticsViewModel = this.f$2;
        Haptics haptics = this.f$3;
        Function1 function1 = this.f$4;
        Animatable animatable = this.f$5;
        Float f = (Float) obj;
        float fFloatValue = f.floatValue();
        if (sliderState.isDragging()) {
            sliderState.setValue(fFloatValue);
            BuildersKt.launch$default(coroutineScope, null, null, new SliderKt$Slider$valueChange$1$1$1(animatable, fFloatValue, null), 3);
        }
        if (sliderHapticsViewModel != null) {
            sliderHapticsViewModel.addVelocityDataPoint(fFloatValue);
        }
        if ((haptics instanceof Haptics.Enabled) && !((Haptics.Enabled) haptics).isDiscrete() && sliderHapticsViewModel != null) {
            sliderHapticsViewModel.onValueChange(fFloatValue);
        }
        function1.invoke(f);
        return Unit.INSTANCE;
    }
}
