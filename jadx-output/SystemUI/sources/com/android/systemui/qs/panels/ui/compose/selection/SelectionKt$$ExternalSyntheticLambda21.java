package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SelectionKt$$ExternalSyntheticLambda21 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ Path f$1;
    public /* synthetic */ State f$2;
    public /* synthetic */ State f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        Path path = this.f$1;
        State state = this.f$2;
        State state2 = this.f$3;
        ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
        Rect rectM2861Recttz77jQw = RectKt.m2861Recttz77jQw(Offset.m2834minusMKHz9U(contentDrawScope.mo3229getCenterF1C5BW0(), SizeKt.m2880getCenteruvyYCjk(((Size) state.getValue()).packedValue)), ((Size) state.getValue()).packedValue);
        DrawScope.m3255drawRoundRectuAw5IA$default(contentDrawScope, ((Color) state2.getValue()).value, rectM2861Recttz77jQw.m2856getTopLeftF1C5BW0(), rectM2861Recttz77jQw.m2854getSizeNHjbRc(), j, null, 0.0f, 0, 240);
        AndroidPath androidPath = (AndroidPath) path;
        androidPath.reset();
        androidPath.addRoundRect(RoundRectKt.m2869RoundRectsniSvfs(rectM2861Recttz77jQw, j), Path.Direction.CounterClockwise);
        int iM2993getIntersectrtfAjoo = ClipOp.Companion.m2993getIntersectrtfAjoo();
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext();
        long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
        canvasDrawScope$drawContext$1.getCanvas().save();
        try {
            ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).mo3237clipPathmtrdDE(androidPath, iM2993getIntersectrtfAjoo);
            ((LayoutNodeDrawScope) contentDrawScope).drawContent();
            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
            throw th;
        }
    }
}
