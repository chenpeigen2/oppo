package androidx.compose.material3;

import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FabVisibleNode$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ float f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
        ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).inset(f, f, f, f);
        try {
            ((LayoutNodeDrawScope) contentDrawScope).drawContent();
            float f2 = -f;
            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).inset(f2, f2, f2, f2);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            float f3 = -f;
            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).inset(f3, f3, f3, f3);
            throw th;
        }
    }
}
