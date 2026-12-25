package com.android.systemui.brightness.ui.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda20 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ SliderState f$1;
    public /* synthetic */ Function4 f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ Animatable f$4;
    public /* synthetic */ long f$5;
    public /* synthetic */ Animatable f$6;
    public /* synthetic */ MutableState f$7;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        SliderState sliderState = this.f$1;
        Function4 function4 = this.f$2;
        long j2 = this.f$3;
        Animatable animatable = this.f$4;
        long j3 = this.f$5;
        Animatable animatable2 = this.f$6;
        MutableState mutableState = this.f$7;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() & 4294967295L)) / 2.0f) - (Float.intBitsToFloat((int) (layoutNodeDrawScope.mo240toSizeXkaWNTQ(j) & 4294967295L)) / 2.0f);
        float coercedValueAsFraction = sliderState.getCoercedValueAsFraction() * Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() >> 32));
        InternalDimensions internalDimensions = InternalDimensions.INSTANCE;
        float fMo239toPx0680j_4 = coercedValueAsFraction - layoutNodeDrawScope.mo239toPx0680j_4(internalDimensions.m5553getThumbTrackGapSizeD9Ej5fM());
        float fMo239toPx0680j_42 = (layoutNodeDrawScope.mo239toPx0680j_4(internalDimensions.m5553getThumbTrackGapSizeD9Ej5fM()) * 2.0f) + fMo239toPx0680j_4;
        float f = fMo239toPx0680j_4 - 0.0f;
        if (Float.intBitsToFloat((int) (layoutNodeDrawScope.mo240toSizeXkaWNTQ(j) >> 32)) < (Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() >> 32)) - fMo239toPx0680j_42) - (layoutNodeDrawScope.mo239toPx0680j_4(internalDimensions.m5551getIconPaddingD9Ej5fM()) * 2.0f)) {
            mutableState.setValue(Boolean.FALSE);
            function4.invoke(layoutNodeDrawScope, Offset.m2828boximpl((Float.floatToRawIntBits(r5) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L)), Color.m2994boximpl(j2), animatable.getValue());
        } else if (Float.intBitsToFloat((int) (layoutNodeDrawScope.mo240toSizeXkaWNTQ(j) >> 32)) < f - (layoutNodeDrawScope.mo239toPx0680j_4(internalDimensions.m5551getIconPaddingD9Ej5fM()) * 2.0f)) {
            mutableState.setValue(Boolean.TRUE);
            function4.invoke(layoutNodeDrawScope, Offset.m2828boximpl((Float.floatToRawIntBits(fMo239toPx0680j_4) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L)), Color.m2994boximpl(j3), animatable2.getValue());
        }
        return Unit.INSTANCE;
    }
}
