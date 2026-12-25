package androidx.compose.material3;

import androidx.compose.material3.tokens.RadioButtonTokens;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class RadioButtonKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        State state2 = this.f$1;
        DrawScope drawScope = (DrawScope) obj;
        float fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(RadioButtonKt.RadioStrokeWidth);
        float f = fMo239toPx0680j_4 / 2.0f;
        DrawScope.m3245drawCircleVaOC9Bg$default(drawScope, ((Color) state.getValue()).value, drawScope.mo239toPx0680j_4(Dp.m4514constructorimpl(RadioButtonTokens.INSTANCE.m2388getIconSizeD9Ej5fM() / 2.0f)) - f, 0L, 0.0f, new Stroke(fMo239toPx0680j_4, 0.0f, 0, 0, null, 30), 0, 108);
        if (Dp.m4513compareTo0680j_4(((Dp) state2.getValue()).value, Dp.m4514constructorimpl(0.0f)) > 0) {
            DrawScope.m3245drawCircleVaOC9Bg$default(drawScope, ((Color) state.getValue()).value, drawScope.mo239toPx0680j_4(((Dp) state2.getValue()).value) - f, 0L, 0.0f, Fill.INSTANCE, 0, 108);
        }
        return Unit.INSTANCE;
    }
}
