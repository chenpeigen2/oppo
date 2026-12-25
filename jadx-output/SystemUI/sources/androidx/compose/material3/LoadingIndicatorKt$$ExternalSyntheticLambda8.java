package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.ShapeUtilKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.graphics.shapes.Morph;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LoadingIndicatorKt$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ Path f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ float[] f$4;
    public /* synthetic */ long f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function0 function0 = this.f$0;
        List list = this.f$1;
        Path path = this.f$2;
        float f = this.f$3;
        float[] fArr = this.f$4;
        long j = this.f$5;
        ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        int size = (int) (list.size() * fFloatValue);
        int size2 = list.size() - 1;
        if (size > size2) {
            size = size2;
        }
        float size3 = (fFloatValue == 1.0f && size == list.size() + (-1)) ? 1.0f : (list.size() * fFloatValue) % 1.0f;
        float f2 = (-fFloatValue) * 180.0f;
        long jMo3229getCenterF1C5BW0 = contentDrawScope.mo3229getCenterF1C5BW0();
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext();
        long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
        canvasDrawScope$drawContext$1.getCanvas().save();
        try {
            ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3241rotateUv8p0NA(f2, jMo3229getCenterF1C5BW0);
            Path path2 = ShapeUtilKt.toPath((Morph) list.get(size), size3, path, 0, false, true, 0.0f, 0.0f);
            LoadingIndicatorKt.m1471processPath3rZdNqA(path2, contentDrawScope.mo3230getSizeNHjbRc(), f, fArr);
            DrawScope.m3251drawPathLG529CI$default(contentDrawScope, path2, j, Fill.INSTANCE, 0, 52);
            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
            throw th;
        }
    }
}
