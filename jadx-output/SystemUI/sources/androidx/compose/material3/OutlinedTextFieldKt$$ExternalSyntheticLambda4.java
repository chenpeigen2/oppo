package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OutlinedTextFieldKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ PaddingValues f$1;
    public /* synthetic */ Alignment.Horizontal f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function0 function0 = this.f$0;
        PaddingValues paddingValues = this.f$1;
        Alignment.Horizontal horizontal = this.f$2;
        ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
        long j = ((Size) function0.invoke()).packedValue;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        if (fIntBitsToFloat > 0.0f) {
            LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
            float fMo239toPx0680j_4 = layoutNodeDrawScope.mo239toPx0680j_4(OutlinedTextFieldKt.OutlinedTextFieldInnerPadding);
            float fAlign = horizontal.align(MathKt.roundToInt(fIntBitsToFloat), MathKt.roundToInt((Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() >> 32)) - r9) - layoutNodeDrawScope.mo239toPx0680j_4(paddingValues.mo430calculateRightPaddingu2uoSUM(layoutNodeDrawScope.getLayoutDirection()))), layoutNodeDrawScope.getLayoutDirection()) + layoutNodeDrawScope.mo239toPx0680j_4(paddingValues.mo429calculateLeftPaddingu2uoSUM(layoutNodeDrawScope.getLayoutDirection()));
            float f = fIntBitsToFloat / 2.0f;
            float f2 = fAlign + f;
            float f3 = (f2 - f) - fMo239toPx0680j_4;
            float f4 = f3 < 0.0f ? 0.0f : f3;
            float f5 = f2 + f + fMo239toPx0680j_4;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() >> 32));
            float f6 = f5 > fIntBitsToFloat2 ? fIntBitsToFloat2 : f5;
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (4294967295L & j));
            float f7 = (-fIntBitsToFloat3) / 2.0f;
            float f8 = fIntBitsToFloat3 / 2.0f;
            int iM2992getDifferencertfAjoo = ClipOp.Companion.m2992getDifferencertfAjoo();
            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) layoutNodeDrawScope.getDrawContext();
            long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
            canvasDrawScope$drawContext$1.getCanvas().save();
            try {
                ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3238clipRectN_I0leg(f4, f7, f6, f8, iM2992getDifferencertfAjoo);
                layoutNodeDrawScope.drawContent();
            } finally {
                ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
            }
        } else {
            ((LayoutNodeDrawScope) contentDrawScope).drawContent();
        }
        return Unit.INSTANCE;
    }
}
