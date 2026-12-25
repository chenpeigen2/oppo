package com.android.systemui.brightness.ui.compose;

import androidx.compose.animation.core.Animatable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValueScope;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda19 implements Function1 {
    public /* synthetic */ Animatable f$0;
    public /* synthetic */ Animatable f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Animatable animatable = this.f$0;
        Animatable animatable2 = this.f$1;
        Object value = animatable.getValue();
        BrightnessSliderMotionTestKeys brightnessSliderMotionTestKeys = BrightnessSliderMotionTestKeys.INSTANCE;
        MotionTestValuesProviderNode.AnonymousClass1 anonymousClass1 = (MotionTestValuesProviderNode.AnonymousClass1) ((MotionTestValueScope) obj);
        anonymousClass1.exportAs(value, brightnessSliderMotionTestKeys.getActiveIconAlpha());
        anonymousClass1.exportAs(animatable2.getValue(), brightnessSliderMotionTestKeys.getInactiveIconAlpha());
        return Unit.INSTANCE;
    }
}
