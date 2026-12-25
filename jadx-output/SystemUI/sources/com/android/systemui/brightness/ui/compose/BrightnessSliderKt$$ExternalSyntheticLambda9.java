package com.android.systemui.brightness.ui.compose;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import com.android.systemui.haptics.slider.SeekableSliderTrackerConfig;
import com.android.systemui.haptics.slider.SliderHapticFeedbackConfig;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ BrightnessSliderKt$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ((SliderHapticsViewModel.Factory) this.f$0).create((MutableInteractionSource) this.f$1, (ClosedFloatingPointRange) this.f$2, Orientation.Horizontal, new SliderHapticFeedbackConfig(0.0f, 0.0f, 0.0f, 0.0f, 0, 1.0f, 0.0f, 0.0f, null, 32511), new SeekableSliderTrackerConfig(0.0f, 0.0f, 15));
            default:
                IntRange intRange = (IntRange) this.f$0;
                return Integer.valueOf(((Number) ((Function1) this.f$1).invoke(Float.valueOf(((((SnapshotMutableIntStateImpl) ((MutableIntState) this.f$2)).getIntValue() - intRange.getFirst()) * 100.0f) / (intRange.getLast() - intRange.getFirst())))).intValue());
        }
    }
}
