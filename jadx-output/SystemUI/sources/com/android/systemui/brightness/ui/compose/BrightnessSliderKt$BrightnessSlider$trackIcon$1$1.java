package com.android.systemui.brightness.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BrightnessSliderKt$BrightnessSlider$trackIcon$1$1 implements Function4 {
    public /* synthetic */ long $iconSize;
    public /* synthetic */ State $painter$delegate;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        DrawScope drawScope = (DrawScope) obj;
        long j = ((Offset) obj2).packedValue;
        long j2 = ((Color) obj3).value;
        float fFloatValue = ((Number) obj4).floatValue();
        float f = drawScope.getLayoutDirection() == LayoutDirection.Rtl ? -1.0f : 1.0f;
        long j3 = this.$iconSize;
        State state = this.$painter$delegate;
        long jMo3229getCenterF1C5BW0 = drawScope.mo3229getCenterF1C5BW0();
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) drawScope.getDrawContext();
        long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
        canvasDrawScope$drawContext$1.getCanvas().save();
        try {
            ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3242scale0AR0LA0(f, 1.0f, jMo3229getCenterF1C5BW0);
            float fIntBitsToFloat = (Float.intBitsToFloat((int) (j >> 32)) - drawScope.mo239toPx0680j_4(InternalDimensions.INSTANCE.m5551getIconPaddingD9Ej5fM())) - Float.intBitsToFloat((int) (drawScope.mo240toSizeXkaWNTQ(j3) >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(fIntBitsToFloat, fIntBitsToFloat2);
            try {
                ((Painter) state.getValue()).m3302drawx_KDEd0(drawScope, drawScope.mo240toSizeXkaWNTQ(j3), fFloatValue, ColorFilter.Companion.m3036tintxETnrds(j2, BlendMode.Companion.m2964getSrcIn0nO6VwU()));
                ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
                return Unit.INSTANCE;
            } finally {
                ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(-fIntBitsToFloat, -fIntBitsToFloat2);
            }
        } catch (Throwable th) {
            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
            throw th;
        }
    }
}
