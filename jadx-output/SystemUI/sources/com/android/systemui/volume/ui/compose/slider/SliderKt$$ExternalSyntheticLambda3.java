package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.material3.SliderState;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ SliderHapticsViewModel f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ SliderState f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SliderHapticsViewModel sliderHapticsViewModel = this.f$0;
        Function1 function1 = this.f$1;
        SliderState sliderState = this.f$2;
        if (sliderHapticsViewModel != null) {
            sliderHapticsViewModel.onValueChangeEnded();
        }
        if (function1 != null) {
            function1.invoke(Float.valueOf(sliderState.getValue()));
        }
        return Unit.INSTANCE;
    }
}
