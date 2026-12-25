package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ Animatable f$1;
    public /* synthetic */ CoroutineScope f$2;
    public /* synthetic */ SnapshotMutableFloatStateImpl f$3;
    public /* synthetic */ AnimationSpec f$4;
    public /* synthetic */ Haptics f$5;
    public /* synthetic */ SliderHapticsViewModel f$6;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SliderState sliderState = this.f$0;
        Animatable animatable = this.f$1;
        CoroutineScope coroutineScope = this.f$2;
        SnapshotMutableFloatStateImpl snapshotMutableFloatStateImpl = this.f$3;
        AnimationSpec animationSpec = this.f$4;
        Haptics haptics = this.f$5;
        SliderHapticsViewModel sliderHapticsViewModel = this.f$6;
        if (sliderState.isDragging()) {
            return Unit.INSTANCE;
        }
        if (((Number) animatable.getTargetValue()).floatValue() != snapshotMutableFloatStateImpl.getFloatValue() && sliderState.getValue() != snapshotMutableFloatStateImpl.getFloatValue()) {
            CoroutineTracingKt.launchTraced$default(coroutineScope, "Slider#animateValue", null, null, new SliderKt$Slider$4$1$1(animatable, sliderState, animationSpec, snapshotMutableFloatStateImpl, haptics, sliderHapticsViewModel, null), 6);
        }
        return Unit.INSTANCE;
    }
}
