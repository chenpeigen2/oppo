package com.android.systemui.flashlight.ui.composable;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda9 implements Function0 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ SliderHapticsViewModel f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ MutableIntState f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.f$0;
        SliderHapticsViewModel sliderHapticsViewModel = this.f$1;
        Function1 function1 = this.f$2;
        MutableIntState mutableIntState = this.f$3;
        if (z) {
            sliderHapticsViewModel.onValueChangeEnded();
            function1.invoke(Integer.valueOf(((SnapshotMutableIntStateImpl) mutableIntState).getIntValue()));
        }
        return Unit.INSTANCE;
    }
}
