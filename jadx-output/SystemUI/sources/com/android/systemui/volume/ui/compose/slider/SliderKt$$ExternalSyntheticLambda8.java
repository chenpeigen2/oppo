package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.volume.ui.compose.slider.Haptics;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.ClosedFloatingPointRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda8 implements Function0 {
    public /* synthetic */ SliderHapticsViewModel.Factory f$0;
    public /* synthetic */ MutableInteractionSource f$1;
    public /* synthetic */ ClosedFloatingPointRange f$2;
    public /* synthetic */ Haptics.Enabled f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SliderHapticsViewModel.Factory factory = this.f$0;
        MutableInteractionSource mutableInteractionSource = this.f$1;
        ClosedFloatingPointRange closedFloatingPointRange = this.f$2;
        Haptics.Enabled enabled = this.f$3;
        return factory.create(mutableInteractionSource, closedFloatingPointRange, enabled.getOrientation(), enabled.getHapticConfigs().getHapticFeedbackConfig(), enabled.getHapticConfigs().getSliderTrackerConfig());
    }
}
