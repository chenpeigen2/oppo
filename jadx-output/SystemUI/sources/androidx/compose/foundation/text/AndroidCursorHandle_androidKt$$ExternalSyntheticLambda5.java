package androidx.compose.foundation.text;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidCursorHandle_androidKt$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ ImageBitmap f$1;
    public /* synthetic */ ColorFilter f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        ImageBitmap imageBitmap = this.f$1;
        ColorFilter colorFilter = this.f$2;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) layoutNodeDrawScope.getDrawContext();
        long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
        canvasDrawScope$drawContext$1.getCanvas().save();
        try {
            DrawTransform transform = canvasDrawScope$drawContext$1.getTransform();
            ((CanvasDrawScopeKt$asDrawTransform$1) transform).translate(f, 0.0f);
            ((CanvasDrawScopeKt$asDrawTransform$1) transform).m3241rotateUv8p0NA(45.0f, Offset.Companion.m2843getZeroF1C5BW0());
            DrawScope.m3247drawImagegbVJVH8$default(layoutNodeDrawScope, imageBitmap, 0L, 0.0f, colorFilter, 0, 46);
            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
            throw th;
        }
    }
}
