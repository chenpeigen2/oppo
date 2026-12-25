package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.material3.internal.ShapeUtilKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.graphics.shapes.Morph;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LoadingIndicatorKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ Animatable f$0;
    public /* synthetic */ Animatable f$1;
    public /* synthetic */ MutableFloatState f$2;
    public /* synthetic */ List f$3;
    public /* synthetic */ Path f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ float[] f$6;
    public /* synthetic */ long f$7;
    public /* synthetic */ MutableIntState f$8;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        long j;
        Animatable animatable = this.f$0;
        Animatable animatable2 = this.f$1;
        MutableFloatState mutableFloatState = this.f$2;
        List list = this.f$3;
        Path path = this.f$4;
        float f = this.f$5;
        float[] fArr = this.f$6;
        long j2 = this.f$7;
        MutableIntState mutableIntState = this.f$8;
        ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
        float fFloatValue = ((Number) animatable.getValue()).floatValue();
        float floatValue = ((SnapshotMutableFloatStateImpl) mutableFloatState).getFloatValue();
        float fFloatValue2 = ((Number) animatable2.getValue()).floatValue() + floatValue + (90.0f * fFloatValue);
        long jMo3229getCenterF1C5BW0 = contentDrawScope.mo3229getCenterF1C5BW0();
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext();
        long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
        canvasDrawScope$drawContext$1.getCanvas().save();
        try {
            ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3241rotateUv8p0NA(fFloatValue2, jMo3229getCenterF1C5BW0);
            Path path2 = ShapeUtilKt.toPath((Morph) list.get(((SnapshotMutableIntStateImpl) mutableIntState).getIntValue()), fFloatValue, path, 0, false, true, 0.0f, 0.0f);
            LoadingIndicatorKt.m1471processPath3rZdNqA(path2, contentDrawScope.mo3230getSizeNHjbRc(), f, fArr);
            j = jMo3235getSizeNHjbRc;
            try {
                DrawScope.m3251drawPathLG529CI$default(contentDrawScope, path2, j2, Fill.INSTANCE, 0, 52);
                ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, j);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, j);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            j = jMo3235getSizeNHjbRc;
        }
    }
}
