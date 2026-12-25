package com.android.systemui.flashlight.ui.composable;

import androidx.compose.material3.SliderState;
import androidx.compose.runtime.State;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValueScope;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda18 implements Function1 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ State f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SliderState sliderState = this.f$0;
        float f = this.f$1;
        Dp dpM4512boximpl = Dp.m4512boximpl(((Dp) this.f$2.getValue()).value);
        VerticalFlashlightSliderMotionTestKeys verticalFlashlightSliderMotionTestKeys = VerticalFlashlightSliderMotionTestKeys.INSTANCE;
        MotionTestValuesProviderNode.AnonymousClass1 anonymousClass1 = (MotionTestValuesProviderNode.AnonymousClass1) ((MotionTestValueScope) obj);
        anonymousClass1.exportAs(dpM4512boximpl, verticalFlashlightSliderMotionTestKeys.getTrackHeight());
        anonymousClass1.exportAs(Dp.m4512boximpl(Dp.m4514constructorimpl((sliderState.getValue() / f) * Specs.INSTANCE.m5773getTRACK_LENGTHD9Ej5fM())), verticalFlashlightSliderMotionTestKeys.getTrackWidth());
        return Unit.INSTANCE;
    }
}
