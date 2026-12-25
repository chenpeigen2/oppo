package com.android.compose.animation;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda9 implements Function1 {
    public /* synthetic */ ExpandableControllerImpl f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ExpandableControllerImpl expandableControllerImpl = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
        if (expandableControllerImpl.getAnimatorState() == null) {
            return Unit.INSTANCE;
        }
        float fMin = Math.min(f == 0.0f ? 1.0f : r0.getWidth() / f, f2 != 0.0f ? r0.getHeight() / f2 : 1.0f);
        long jMo3229getCenterF1C5BW0 = contentDrawScope.mo3229getCenterF1C5BW0();
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext();
        long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
        canvasDrawScope$drawContext$1.getCanvas().save();
        try {
            ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3242scale0AR0LA0(fMin, fMin, jMo3229getCenterF1C5BW0);
            ((LayoutNodeDrawScope) contentDrawScope).drawContent();
            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
            throw th;
        }
    }
}
