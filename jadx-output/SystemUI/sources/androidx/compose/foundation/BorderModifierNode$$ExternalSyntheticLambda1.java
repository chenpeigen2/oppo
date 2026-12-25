package androidx.compose.foundation;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BorderModifierNode$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Brush f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ long f$5;
    public /* synthetic */ long f$6;
    public /* synthetic */ Stroke f$7;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        long j;
        boolean z = this.f$0;
        Brush brush = this.f$1;
        long j2 = this.f$2;
        float f = this.f$3;
        float f2 = this.f$4;
        long j3 = this.f$5;
        long j4 = this.f$6;
        Stroke stroke = this.f$7;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        if (z) {
            DrawScope.m3254drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, brush, 0L, 0L, j2, 0.0f, null, null, 0, 246);
        } else if (Float.intBitsToFloat((int) (j2 >> 32)) < f) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() >> 32)) - f2;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() & 4294967295L)) - f2;
            int iM2992getDifferencertfAjoo = ClipOp.Companion.m2992getDifferencertfAjoo();
            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) layoutNodeDrawScope.getDrawContext();
            long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
            canvasDrawScope$drawContext$1.getCanvas().save();
            try {
                ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3238clipRectN_I0leg(f2, f2, fIntBitsToFloat, fIntBitsToFloat2, iM2992getDifferencertfAjoo);
                try {
                    DrawScope.m3254drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, brush, 0L, 0L, j2, 0.0f, null, null, 0, 246);
                    ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
                } catch (Throwable th) {
                    th = th;
                    j = jMo3235getSizeNHjbRc;
                    ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, j);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                j = jMo3235getSizeNHjbRc;
            }
        } else {
            DrawScope.m3254drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, brush, j3, j4, BorderKt.m148shrinkKibmq7A(f, j2), 0.0f, stroke, null, 0, 208);
        }
        return Unit.INSTANCE;
    }
}
