package androidx.compose.foundation;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BorderModifierNode$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ Rect f$0;
    public /* synthetic */ Ref$ObjectRef f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ ColorFilter f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        float f;
        Rect rect = this.f$0;
        Ref$ObjectRef ref$ObjectRef = this.f$1;
        long j = this.f$2;
        ColorFilter colorFilter = this.f$3;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        float left = rect.getLeft();
        float top = rect.getTop();
        ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) layoutNodeDrawScope.getDrawContext()).getTransform()).translate(left, top);
        try {
            ImageBitmap imageBitmap = (ImageBitmap) ref$ObjectRef.element;
            f = left;
            try {
                DrawScope.m3246drawImageAZ2fEMs$default(layoutNodeDrawScope, imageBitmap, 0L, j, 0L, 0L, 0.0f, null, colorFilter, 0, 0, 890);
                ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) layoutNodeDrawScope.getDrawContext()).getTransform()).translate(-f, -top);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) layoutNodeDrawScope.getDrawContext()).getTransform()).translate(-f, -top);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            f = left;
        }
    }
}
