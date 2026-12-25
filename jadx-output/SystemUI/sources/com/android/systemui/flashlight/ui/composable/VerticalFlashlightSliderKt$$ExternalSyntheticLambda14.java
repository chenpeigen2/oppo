package com.android.systemui.flashlight.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.SliderState;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValueScope;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda14 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SliderState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        SliderState sliderState = this.f$0;
        switch (i) {
            case 0:
                ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
                float coercedValueAsFraction = sliderState.getCoercedValueAsFraction() * Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() >> 32));
                Specs specs = Specs.INSTANCE;
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
                float fMo239toPx0680j_4 = coercedValueAsFraction - layoutNodeDrawScope.mo239toPx0680j_4(specs.m5766getTHUMB_CENTER_TO_GAP_OUTSIDED9Ej5fM());
                float fIntBitsToFloat = Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() & 4294967295L));
                float fMo239toPx0680j_42 = layoutNodeDrawScope.mo239toPx0680j_4(specs.m5766getTHUMB_CENTER_TO_GAP_OUTSIDED9Ej5fM()) + (sliderState.getCoercedValueAsFraction() * Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() >> 32)));
                int iM2992getDifferencertfAjoo = ClipOp.Companion.m2992getDifferencertfAjoo();
                CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext();
                long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
                canvasDrawScope$drawContext$1.getCanvas().save();
                try {
                    ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3238clipRectN_I0leg(fMo239toPx0680j_4, 0.0f, fMo239toPx0680j_42, fIntBitsToFloat, iM2992getDifferencertfAjoo);
                    layoutNodeDrawScope.drawContent();
                    ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
                    throw th;
                }
            default:
                ((MotionTestValuesProviderNode.AnonymousClass1) ((MotionTestValueScope) obj)).exportAs(Float.valueOf((sliderState.getCoercedValueAsFraction() * (-0.88f)) + 1.0f), VerticalFlashlightSliderMotionTestKeys.INSTANCE.getTrackEndAlpha());
                return Unit.INSTANCE;
        }
    }
}
