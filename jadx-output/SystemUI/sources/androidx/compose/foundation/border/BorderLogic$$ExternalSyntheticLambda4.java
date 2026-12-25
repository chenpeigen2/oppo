package androidx.compose.foundation.border;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BorderLogic$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ Rect f$0;
    public /* synthetic */ Outline.Generic f$1;
    public /* synthetic */ Brush f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ AndroidPath f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        DrawScope drawScope;
        Path path;
        Stroke stroke;
        Rect rect = this.f$0;
        Outline.Generic generic = this.f$1;
        Brush brush = this.f$2;
        float f = this.f$3;
        AndroidPath androidPath = this.f$4;
        DrawScope drawScope2 = (DrawScope) obj;
        float f2 = -rect.getLeft();
        float f3 = -rect.getTop();
        ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope2.getDrawContext()).getTransform()).translate(f2, f3);
        try {
            path = generic.getPath();
            stroke = new Stroke(f * 2.0f, 0.0f, 0, 0, null, 30);
            drawScope = drawScope2;
        } catch (Throwable th) {
            th = th;
            drawScope = drawScope2;
        }
        try {
            DrawScope.m3250drawPathGBMwjPU$default(drawScope, path, brush, 0.0f, stroke, null, 0, 52);
            float fIntBitsToFloat = (Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)) + 1.0f) / Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32));
            float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L));
            long jMo3229getCenterF1C5BW0 = drawScope.mo3229getCenterF1C5BW0();
            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) drawScope.getDrawContext();
            long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
            canvasDrawScope$drawContext$1.getCanvas().save();
            try {
                ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3242scale0AR0LA0(fIntBitsToFloat, fIntBitsToFloat2, jMo3229getCenterF1C5BW0);
                DrawScope.m3250drawPathGBMwjPU$default(drawScope, androidPath, brush, 0.0f, null, null, BlendMode.Companion.m2939getClear0nO6VwU(), 28);
                ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(-f2, -f3);
                return Unit.INSTANCE;
            } finally {
                canvasDrawScope$drawContext$1.getCanvas().restore();
                canvasDrawScope$drawContext$1.mo3236setSizeuvyYCjk(jMo3235getSizeNHjbRc);
            }
        } catch (Throwable th2) {
            th = th2;
            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(-f2, -f3);
            throw th;
        }
    }
}
